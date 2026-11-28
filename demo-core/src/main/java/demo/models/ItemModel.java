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
    private String badge;

    @ValueMapValue
    private String note;

    @ValueMapValue
    private String rate;

    @ValueMapValue
    private String ctaLabel;

    @ValueMapValue
    private String ctaHref;

    public String getHeading() {
        return (title == null || title.isBlank()) ? "(Chua co tieu de)" : title;
    }

    public String getBadge() {
        return (badge == null || badge.isBlank()) ? null : badge;
    }

    public String getNote() {
        return (note == null || note.isBlank()) ? null : note;
    }

    public String getRateLabel() {
        if (rate == null || rate.isBlank()) {
            return null;
        }
        return "Ty le / Muc ap dung: " + rate;
    }

    public String getCtaLabel() {
        return (ctaLabel == null || ctaLabel.isBlank()) ? null : ctaLabel;
    }

    public String getCtaHref() {
        return (ctaHref == null || ctaHref.isBlank()) ? "#" : ctaHref;
    }
}
