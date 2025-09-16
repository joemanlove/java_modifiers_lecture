// final applied to classes would mean that we're never going to extend this class
// abstract applied to classes means there can never be an object created from this class

public abstract class Account {

    // optional modifiers for variables
    // final variables can't be changed
    // static variables are shared between all objects of the class
    // transient variables are skipped during serialization
    // volatile variables are visible across threads

    // accessible from anywhere
    public String nickname;

    // accessible from within the same class (not accessible even from subclasses)
    private int pin;

    // accessible from within the same package and also subclasses
    protected double balance;

    // accessible from within the same package (package-private/default)
    int overdraftLimit;

    Account(){

    }

    // static methods can only be used by the class, not instances
    // final methods can't be overridden in subclasses
    // abstract methods can't have a body and must be overridden in a subclass
    // synchronized methods are from multithreading
    // native methods are for writing methods in other languages
    protected final void setPin(){

    }

}
