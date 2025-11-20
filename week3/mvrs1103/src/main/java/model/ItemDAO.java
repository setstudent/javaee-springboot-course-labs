package model;

import java.util.ArrayList;
import java.util.List;

public class ItemDAO {
    private List<Item> itemList = new ArrayList<>();

    private static ItemDAO ourInstance = new ItemDAO();
    static {
    	   getInstance().createItem("SK001", "Apple", 50);
    	   getInstance().createItem("SK002", "Banana", 60);
    	   getInstance().createItem("SK003", "Cherry", 200);
    }
    public static ItemDAO getInstance() {
    	
        return ourInstance;
    }

    public boolean createItem(String sku,String n,double p) {
        Item itemToStore = new Item(sku,n,p);      
        return itemList.add(itemToStore);
    }

    public boolean itemExists(String sku) {
        for (Item item : itemList) {
            if (item.getSku().equals(sku)) {
                return true;
            }
        }
        return false;
    }

    
    public List<Item> getItemList() {
        return itemList;
    }

    public Item getItemBySku(String sku) {
        for (Item item : itemList) {
            if (item.getSku().equals(sku)) {
                return item;
            }
        }

        return null;
    }
    
    public boolean  updateItem(String sku,Item item) {
    	    Item found=itemList.stream().filter(i->i.getSku().equals(sku)).findAny().orElse(null);
    	    if(found!=null) {    	    	    
    	    	   found.setName(item.getName()); 
    	    	   found.setPrice(item.getPrice());
    	    	   return true;
    	    }else{
    	    	   return false;
    	    }
    }
    
    public boolean deleteItem(String sku) {
    	  Item found=itemList.stream().filter(i->i.getSku().equals(sku)).findAny().orElse(null);
  	    if(found!=null) {
  	    	   itemList.remove(found);
  	    	   return true;
  	    }else{
  	    	   return false;
  	    }
    }
}

