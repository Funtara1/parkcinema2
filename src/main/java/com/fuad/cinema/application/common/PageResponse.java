import java.util.List;

public class PageResponse<T> {

    private final List<T> items;
    private final long total;

    public PageResponse(List<T> items, long total) {
        this.items = items;
        this.total = total;
    }

    public List<T> getItems() {
        return items;
    }

    public long getTotal() {
        return total;
    }
}