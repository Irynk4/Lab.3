package work3.task1;

import work3.task2.Glyph;
import work3.task2.GlyphFactory;

/**
 * Main class to demonstrate the lab work.
 * Contains the main() method which runs demonstrations for
 * Variant 5 (Decorator) and Variant 0 (Flyweight).
 *
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("=============================================");
        System.out.println("Демонстрація Завдання 1 (DECORATOR)");
        System.out.println("=============================================");
        demonstrateDecorator();

        System.out.println("\n=============================================");
        System.out.println("Демонстрація Завдання 2 (FLYWEIGHT)");
        System.out.println("=============================================");
        demonstrateFlyweight();
    }

    /**
     * Demonstrates the Decorator pattern as per Variant 5 requirements.
     *
     */
    private static void demonstrateDecorator() {

        GraphicElement baseCircle = new Circle();
        System.out.println("\n--- 1. Базове Коло ---");
        System.out.println("Опис: " + baseCircle.getDescription());
        baseCircle.draw();


        GraphicElement circleWithBorder = new BorderDecorator(new Circle(), 2);
        System.out.println("\n--- 2. Коло з Рамкою ---");
        System.out.println("Опис: " + circleWithBorder.getDescription());
        circleWithBorder.draw();


        GraphicElement circleWithShadow = new ShadowDecorator(new Circle());
        System.out.println("\n--- 3. Коло з Тінню ---");
        System.out.println("Опис: " + circleWithShadow.getDescription());
        circleWithShadow.draw();


        GraphicElement complexCircle = new BorderDecorator(
                new ShadowDecorator(
                        new Circle()
                ), 5
        );
        System.out.println("\n--- 4. Комбіноване Коло (Тінь -> Рамка) ---");
        System.out.println("Опис: " + complexCircle.getDescription());
        complexCircle.draw();


        System.out.println("\n--- 5. Комбінований Прямокутник (Рамка -> Тінь) ---");
        GraphicElement complexRectangle = new ShadowDecorator(
                new BorderDecorator(
                        new Rectangle(), 3
                )
        );
        System.out.println("Опис: " + complexRectangle.getDescription());
        complexRectangle.draw();
    }

    /**
     * Demonstrates the Flyweight pattern as per Variant 0 requirements.
     *
     */
    private static void demonstrateFlyweight() {
        GlyphFactory factory = new GlyphFactory();

        String document = "ЛАЛАЛАЛАЛА";
        System.out.println("Малюємо рядок: " + document);

        int x = 10;
        int y = 20;

        for (char c : document.toCharArray()) {

            Glyph glyph = factory.getGlyph(c);

            glyph.draw(x, y);
            x += 12;
        }

        System.out.println("\n--- Статистика Flyweight ---");
        System.out.println("Довжина рядка: " + document.length() + " символів.");
        System.out.println("Унікальних гліфів у пам'яті (розмір пулу): " + factory.getPoolSize());
        System.out.println("Висновок: замість " + document.length() + " об'єктів-гліфів було створено лише " + factory.getPoolSize());
    }
}