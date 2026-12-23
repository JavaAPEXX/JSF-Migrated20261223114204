package mx.com.sidlors.core.bean;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import java.io.Serializable;

@Named
@SessionScoped
public class UserBean implements Serializable {

	private static final long serialVersionUID = 1L;

	  @Inject
	  private MessageBean messageBean;

	  public void setMessageBean(MessageBean messageBean) {
	    this.messageBean = messageBean;
	  }

	  private String name;

	  public String getName() {
	    return name;
	  }

	  public void setName(String name) {
	    this.name = name;
	  }

	  public String getSayWelcome(){
	    //check if null?
	    if("".equals(name) || name ==null){
	      return "";
	    }else{
	      return messageBean.getSayWelcome() + name;
	    }
	  }
  
}