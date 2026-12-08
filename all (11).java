abstract class Camera {
    abstract void clickPhoto();
}

class SmartphoneCamera extends Camera {
    void clickPhoto() { 
    System.out.println("Photo Saved!"); 
    }
}

class hi {
    public static void main(String[] args) {
        Camera cam = new SmartphoneCamera();
        cam.clickPhoto(); 
    }
}
