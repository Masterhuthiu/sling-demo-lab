package demo.models;

import org.apache.sling.api.resource.Resource;
import org.apache.sling.models.annotations.DefaultInjectionStrategy;
import org.apache.sling.models.annotations.Model;
import org.apache.sling.models.annotations.injectorspecific.Self;
import org.apache.sling.models.annotations.injectorspecific.ValueMapValue;

import java.util.ArrayList;
import java.util.List;

@Model(adaptables = Resource.class,
       defaultInjectionStrategy = DefaultInjectionStrategy.OPTIONAL)
public class PageModel {

    @Self
    private Resource resource;

    @ValueMapValue
    private String title;

    @ValueMapValue
    private String description;

    @ValueMapValue
    private String ctaLabel;

    @ValueMapValue
    private String ctaHref;

    @ValueMapValue
    private String footerText;

    public String getTitle() {
        return title != null && !title.isBlank() ? title : "Giai phap Huu tri Doanh nghiep";
    }

    public String getDescription() {
        return description;
    }

    public String getCtaLabel() {
        return ctaLabel != null && !ctaLabel.isBlank() ? ctaLabel : "Tim hieu chuong trinh";
    }

    public String getCtaHref() {
        return ctaHref != null && !ctaHref.isBlank() ? ctaHref : "#chuong-trinh";
    }

    public String getFooterText() {
        return footerText != null && !footerText.isBlank()
                ? footerText
                : "Demo kien truc JCR -> Sling -> HTL -> Sling Model (phong cach trang tai chinh & huu tri)";
    }

    public List<Resource> getItems() {
        List<Resource> children = new ArrayList<>();
        if (resource != null) {
            resource.listChildren().forEachRemaining(children::add);
        }
        return children;
    }
}
