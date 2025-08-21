package ra.session04_ex01.config;

import org.springframework.web.filter.CharacterEncodingFilter;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

import javax.servlet.Filter;


public class DispatcherServletInit extends AbstractAnnotationConfigDispatcherServletInitializer {
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[0];
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        //cấu hình servlet liên quan tới web
        return new Class[]{AppConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        //cấu hình ánh xạ đường dẫn
        return new String[]{"/"};
    }
    @Override
    protected Filter[] getServletFilters(){
        CharacterEncodingFilter characterEncodingFilter = new CharacterEncodingFilter("UTF-8",true);
        return new Filter[]{(Filter) characterEncodingFilter};
    }
}
