package ucu.apps.lab82.decorators;

import ucu.apps.lab82.Item;

public class PaperDecorator implements ItemDecorator{
    Item item;
    
    public PaperDecorator(Item item) {
        this.item = item;
    }

    public int getPrice() {
        return 4 + item.getPrice();
    }

    public String getDescription(){
        return "Paper: 4 dollars";
    }    
}
