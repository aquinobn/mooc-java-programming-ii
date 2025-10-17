public class Hideout<T> {
    
    private T hiddenObj;

    public Hideout() {

    }

    public void putIntoHideout(T toHide) {
        hiddenObj = toHide;        
    }

    public T takeFromHideout() {
        if (hiddenObj == null) {
            return null;
        }
        T auxObj = hiddenObj;
        hiddenObj = null;
        return auxObj;
    }

    public boolean isInHideout() {
        if (hiddenObj == null) {
            return false;
        }
        return true;
    }
}
