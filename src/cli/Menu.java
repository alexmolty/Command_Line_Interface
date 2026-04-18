package cli;

public class Menu {
    Item[] items;
    InputOutput inOut;

    public Menu(Item[] items, InputOutput inOut) {
        this.items = items;
        this.inOut = inOut;
    }

    public void runMenu() {
        if (items == null || items.length == 0) {
            return;
        }
        while (true) {
            for (int i = 0; i < items.length; i++) {
                inOut.outputLine((i + 1) + ". " + items[i].displayName());
            }
            Integer selected = inOut.inputInteger("Please enter item number", 1, items.length);
            if (selected == null || items[selected - 1].isExit())
                return;
            try {
                items[selected - 1].perform();
            } catch (Exception e) {
                inOut.outputLine("Error: " + e.getMessage());
            }
        }
    }
}
