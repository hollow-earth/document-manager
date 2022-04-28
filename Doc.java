import java.util.ArrayList;

public class Doc {
    private String name;
    private ArrayList<String> categories = new ArrayList<>();
    private ArrayList<String> tags = new ArrayList<>();
    private String location;
    

    Doc(String name, String location){
        this.name = name;
        this.location = location;
    }

    Doc(String name, ArrayList<String> categories, String location){
        this.name = name;
        this.categories = categories;
        this.location = location;
    }

    Doc(String name, ArrayList<String> categories, ArrayList<String> tags, String location){
        this.name = name;
        this.categories = categories;
        this.tags = tags;
        this.location = location;
    }

    String getName(){
        return name;
    }

    int setName(String newName){
        if (!isEmptyHelper(newName)) {
            name = newName;
            return 0;
        }
        return -1;
    }

    String getLocation(){
        return location;
    }

    int setNewLocation(String newLocation){
        if(!isEmptyHelper(newLocation)){
            this.location = newLocation;
            return 0;
        }
        return -1;
    }

    int addCategories(String newCategory){
        if (!isEmptyHelper(newCategory)){
            int i = categories.indexOf(newCategory);
            if (i == -1){
                categories.add(newCategory);
                return 0;
            }
            return 1;
        }
        return -1;
    }

    int addCategories(String[] newCategory){
        if (newCategory != null){
            for (String a : newCategory){
                int i = categories.indexOf(a);
                if (i == -1 && isEmptyHelper(a)) categories.add(a);
            }
            return 0;
        }
        return -1;
    }

    int removeCategories(String category){
        if (!isEmptyHelper(category)) {
            int i = tags.indexOf(category);
            if (i != -1) {
                categories.remove(i);
                return 0;
            }
            return 1;
        }
        return -1;
    }

    int removeCategories(String[] category){
        if (category != null){
            for (String a : category){
                int i = tags.indexOf(a);
                if (i != -1 && !isEmptyHelper(a)) categories.remove(i);
            }
            return 0;
        }
        return -1;
    }

    String getExtension(){
        int i = location.lastIndexOf('.');
        if (i > 0) return location.substring(i+1);
        return null;
    }

    ArrayList<String> getCategories() { 
        return categories;
    }

    ArrayList<String> getTags() {
        return tags;
    }

    Boolean isEmptyHelper(String str){
        if (str != null && !str.trim().isEmpty()) return false;
        else return true;
    }

    int addTag(String tag){
        if (!isEmptyHelper(tag)) {
            int i = tags.indexOf(tag);
            if (i == -1){
                tags.add(tag);
                return 0; // Successful add
            }
            return 1; // If is already contained, return 1
        }
        return -1; // If null or empty, return -1
    }

    int addTag(String[] tag){
        if (tag != null){
            for (String a : tag){
                int i = tags.indexOf(a);
                if (i == -1 && isEmptyHelper(a)) tags.add(a);
            }
            return 0;
        }
        return -1;
    }

    int removeTag(String tag){
        if (!isEmptyHelper(tag)) {
            int i = tags.indexOf(tag);
            if (i != -1) {
                tags.remove(i);
                return 0;
            }
            return 1;
        }
        return -1;
    }

    int removeTag(String[] tag){
        if (tag != null){
            for (String a : tag){
                int i = tags.indexOf(a);
                if (i != -1 && !isEmptyHelper(a)) tags.remove(i);
            }
            return 0;
        }
        return -1;
    }
}