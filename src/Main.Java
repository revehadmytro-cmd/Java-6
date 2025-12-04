import ua.model.Agent;
import ua.model.Property;
import ua.repository.AgentRepository;
import ua.repository.PropertyRepository;

import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // 1. Підготовка даних (використовуємо репозиторії з ЛР 5)
        AgentRepository agentRepo = new AgentRepository();
        agentRepo.add(new Agent("Дмитро", "Ревега", "+380950197503"));
        agentRepo.add(new Agent("Іван", "Бойко", "0501112233"));
        agentRepo.add(new Agent("Олег", "Ян", "0670000000")); // Коротке прізвище

        PropertyRepository propRepo = new PropertyRepository();
        propRepo.add(new Property("Чернівці, Головна", 120000, 75.5));
        propRepo.add(new Property("Київ, Хрещатик", 500000, 100.0));
        propRepo.add(new Property("Село, Зелена", 30000, 200.0));
        propRepo.add(new Property("Львів, Ринок", 85000, 45.0));

        // Отримуємо списки для роботи
        List<Agent> agents = agentRepo.getAll();
        List<Property> properties = propRepo.getAll();

        System.out.println("=== 1. Фільтрація (Stream API) ===");
        System.out.println("Нерухомість дешевша за 100,000$:");
        
        properties.stream()
                .filter(p -> p.getPrice() < 100000) // Лямбда: ціна менше 100к
                .forEach(System.out::println);      // Вивід кожного знайденого

        
        System.out.println("\n=== 2. Сортування (Stream API) ===");
        System.out.println("Агенти, відсортовані за довжиною прізвища:");
        
        List<Agent> sortedAgents = agents.stream()
                .sorted((a1, a2) -> Integer.compare(a1.getLastName().length(), a2.getLastName().length()))
                .collect(Collectors.toList());
        
        sortedAgents.forEach(System.out::println);


        System.out.println("\n=== 3. Перетворення (Map) ===");
        System.out.println("Список тільки адрес (String):");
        
        List<String> addresses = properties.stream()
                .map(Property::getAddress) // Беремо тільки адресу з кожного об'єкта
                .filter(addr -> addr.startsWith("Ч") || addr.startsWith("К")) // Тільки Чернівці або Київ
                .collect(Collectors.toList());

        addresses.forEach(a -> System.out.println(" -> " + a));


        System.out.println("\n=== 4. Статистика (Average) ===");
        
        double averagePrice = properties.stream()
                .mapToDouble(Property::getPrice) // Перетворюємо потік на числа (ціни)
                .average()                       // Рахуємо середнє
                .orElse(0);                      // Якщо список пустий, повернемо 0
        
        System.out.printf("Середня ціна нерухомості: %.2f $\n", averagePrice);
        
        
        System.out.println("\n=== 5. Пошук (FindFirst) ===");
        // Знайти першу квартиру, яка більше 80 кв.м.
        Property bigProp = properties.stream()
                .filter(p -> p.getArea() > 80)
                .findFirst()
                .orElse(null);
                
        if (bigProp != null) {
            System.out.println("Знайдено велику квартиру: " + bigProp);
        } else {
            System.out.println("Великих квартир не знайдено.");
        }
    }
}