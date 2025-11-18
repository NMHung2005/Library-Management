
package app;

import javafx.fxml.FXML;
import javafx.scene.control.Button;


public abstract class NavigationController extends BaseController {
    
    @FXML
    protected Button backButton;


    @FXML
    private void onBackButtonClicked() {
        loadScene(getBackFxml(), getBackTitle(), backButton);
    }

 
    protected abstract String getBackFxml();


    protected abstract String getBackTitle();


    protected void initializeNavigation() {
        if (backButton != null) {
            ButtonSoundUtil.addClickSound(backButton);
        }
    }

    public void setupNavigation() {
        initializeNavigation();
    }
}