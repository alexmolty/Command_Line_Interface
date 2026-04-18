package items;

import cli.*;

public class ItemsAppl {
    private static final String FORMAT = "dd.MM.yyyy";

    public static void main(String[] args) {
        InputOutput inOut = new ConsoleInputOutput();
        Item[] items = {
                new DateAfterBeforeItem(inOut, FORMAT),
                new DaysBetweenTwoDatesItem(inOut, FORMAT),
                new DayOfWeekItem(inOut, FORMAT),
                new GetNextFriday13Item(inOut, FORMAT),
                new ExitItem()
        };
        Menu menu = new Menu(items, inOut);
        menu.runMenu();
    }
}
