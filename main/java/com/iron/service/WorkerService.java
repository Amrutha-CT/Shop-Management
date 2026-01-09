package com.iron.service;

import com.iron.entity.Worker;
import java.util.List;

public interface WorkerService {
    List<Worker> getAllWorkers();
    void saveWorker(Worker worker);
    Worker getWorkerById(Long id);
    void deleteWorker(Long id);
}