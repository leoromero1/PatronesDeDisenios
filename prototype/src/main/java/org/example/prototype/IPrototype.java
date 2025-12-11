package org.example.prototype;

public interface IPrototype<T extends IPrototype> extends Cloneable {
    //clonacion simple
    public T clone();

    //Clonacion profunda
    public T deepClone();
}
