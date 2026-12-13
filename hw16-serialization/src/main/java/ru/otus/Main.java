package ru.otus;
import ru.otus.dataprocessor.*;
import java.util.Map;

public class Main {
    static void main() {
        try {
            Loader loader = new ResourcesFileLoader("measurements.json");
            Processor processor = new ProcessorAggregator();
            Serializer serializer = new FileSerializer("result.json");

            Map<String, Double> result = processor.process(loader.load());
            serializer.serialize(result);
            System.out.println("Результат сохранён в result.json");
        } catch (FileProcessException e) {
            System.err.println("Ошибка обработки файла: " + e.getMessage());
        }
    }
}
