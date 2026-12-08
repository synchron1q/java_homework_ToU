package detectors;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CompletionService;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicLong;

public class CyberDetectorsApp {
    private static final int TOTAL_ELEMENTS = 100000;
    private static final int SEGMENTS = 20;

    public static void main(String[] args) throws Exception {
        int[] data = new int[TOTAL_ELEMENTS];
        Random random = new Random(12345);
        for (int i = 0; i < TOTAL_ELEMENTS; i++) {
            data[i] = random.nextInt(10000) + 1;
        }
        int segSize = TOTAL_ELEMENTS / SEGMENTS;

        System.out.println("=== Этап 1-2: Ручные потоки и AtomicLong ===");
        long t1 = System.currentTimeMillis();
        AtomicLong globalSum = new AtomicLong(0);
        Thread[] threads = new Thread[SEGMENTS];
        for (int i = 0; i < SEGMENTS; i++) {
            final int id = i + 1;
            final int start = i * segSize;
            final int end = (i == SEGMENTS - 1) ? TOTAL_ELEMENTS - 1 : (i + 1) * segSize - 1;
            threads[i] = new Thread(() -> {
                long localSum = 0;
                for (int idx = start; idx <= end; idx++) {
                    localSum += data[idx];
                }
                globalSum.addAndGet(localSum);
                System.out.println("[Детектор-#" + id + "] Сектор " + start + "-" + end + " просканирован. Сумма = " + localSum);
            });
            threads[i].start();
        }
        for (Thread t : threads) {
            t.join();
        }
        long manualTime = System.currentTimeMillis() - t1;
        System.out.println("[Центральный ИИ] Общая сумма данных = " + globalSum.get());

        System.out.println("\n=== Этап 3-4: ExecutorService + Callable<Result> + Аномалии ===");
        long t2 = System.currentTimeMillis();
        ExecutorService executor = Executors.newFixedThreadPool(8);
        List<Callable<Result>> tasks = new ArrayList<>();
        for (int i = 0; i < SEGMENTS; i++) {
            final int id = i + 1;
            final int start = i * segSize;
            final int end = (i == SEGMENTS - 1) ? TOTAL_ELEMENTS - 1 : (i + 1) * segSize - 1;
            tasks.add(() -> {
                long s = 0;
                int anom = 0;
                for (int idx = start; idx <= end; idx++) {
                    s += data[idx];
                    if (data[idx] > 9000) {
                        anom++;
                    }
                }
                return new Result(id, start, end, s, anom);
            });
        }
        List<Future<Result>> futures = executor.invokeAll(tasks);
        long execSum = 0;
        int execAnomalies = 0;
        for (Future<Result> f : futures) {
            Result r = f.get();
            execSum += r.sum;
            execAnomalies += r.anomalies;
        }
        long execTime = System.currentTimeMillis() - t2;
        System.out.println("[Центральный ИИ] Общая сумма = " + execSum);
        System.out.println("[Центральный ИИ] Найдено аномалий = " + execAnomalies);

        System.out.println("\n=== Этап 5: CompletionService ===");
        long t3 = System.currentTimeMillis();
        CompletionService<Result> completionService = new ExecutorCompletionService<>(executor);
        for (Callable<Result> task : tasks) {
            completionService.submit(task);
        }
        long compSum = 0;
        int compAnomalies = 0;
        for (int i = 0; i < SEGMENTS; i++) {
            Result r = completionService.take().get();
            compSum += r.sum;
            compAnomalies += r.anomalies;
            System.out.println("[Центральный ИИ] Получен отчет от Детектора-#" + r.detectorId + ": сумма = " + r.sum + ", аномалий = " + r.anomalies);
        }
        long compTime = System.currentTimeMillis() - t3;
        System.out.println("[Центральный ИИ] Итоговая сумма = " + compSum + ", аномалий = " + compAnomalies);
        executor.shutdown();

        System.out.println("\n=== Этап 6: CyclicBarrier (2 фазы) ===");
        int phaseWorkers = 10;
        ExecutorService barrierPool = Executors.newFixedThreadPool(phaseWorkers);
        CyclicBarrier barrier = new CyclicBarrier(
            phaseWorkers,
            () -> System.out.println("[ИИ-координатор] Все детекторы завершили фазу 1. Начинаем фазу 2.")
        );
        List<Future<?>> phaseFutures = new ArrayList<>();
        for (int i = 0; i < phaseWorkers; i++) {
            final int id = i + 1;
            final int start1 = i * 5000;
            final int end1 = start1 + 4999;
            final int start2 = 50000 + i * 5000;
            final int end2 = start2 + 4999;
            phaseFutures.add(barrierPool.submit(() -> {
                long s1 = 0;
                for (int k = start1; k <= end1; k++) {
                    s1 += data[k];
                }
                System.out.println("[Детектор-" + id + "] Фаза 1 завершена. Сумма = " + s1);
                try {
                    barrier.await();
                } catch (Exception e) {
                    Thread.currentThread().interrupt();
                }
                long s2 = 0;
                for (int k = start2; k <= end2; k++) {
                    s2 += data[k];
                }
                System.out.println("[Детектор-" + id + "] Фаза 2 завершена. Сумма = " + s2);
            }));
        }
        for (Future<?> pf : phaseFutures) {
            pf.get();
        }
        barrierPool.shutdown();

        System.out.println("\n=== Этап 7: Сравнение производительности ===");
        System.out.println("[ИИ-Аналитик] Время выполнения:");
        System.out.println("- Ручные потоки: " + manualTime + " мс");
        System.out.println("- ExecutorService: " + execTime + " мс");
        System.out.println("- CompletionService: " + compTime + " мс");
    }
}
