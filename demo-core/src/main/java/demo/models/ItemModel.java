package demo.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

@Model(adaptables = Resource.class,
       defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class ItemModel {

    @ValueMapValue
    private String title;

    @ValueMapValue
    private String note;

    @ValueMapValue
    private String rate;

    public String getHeading() {
        return title == null ? "(Chua co tieu de)" : "Muc: " + title;
    }

    public String getNote() {
        return note;
    }

    public String getRateLabel() {
        if (rate == null || rate.isBlank()) {
            return null;
        }
        return "Ty le: " + rate;
    }
}
