import java.util.Objects;

public class OneItemBox extends Box {

    private Item oneItem;

    public OneItemBox() {
        this.oneItem = null;
    }

    @Override
    public void add(Item item) {

        if (Objects.isNull(item)) {
            return;
        }
        if (Objects.isNull(oneItem)) {
            this.oneItem = item;
        }
    }

    @Override
    public boolean isInBox(Item item) {

        if (Objects.isNull(oneItem)) {
            return false;
        }
        if (oneItem.equals(item)) {
            return true;
        }
        return false;
    }

}
