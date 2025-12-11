package org.example;

import org.example.domain.Address;
import org.example.domain.Contact;
import org.example.domain.Phone;

import java.util.ArrayList;
import java.util.List;

public class Employee {

    private String name;
    private String lastName;
    private long dni;
    private Address address;
    private List<Phone> phones = new ArrayList<>();
    private List<Contact> contacts = new ArrayList<>();

    public Employee() {
    }

    public Employee(String name, String lastName, long dni, Address address, List<Phone> phone, List<Contact> contacts) {
        this.name = name;
        this.lastName = lastName;
        this.dni = dni;
        this.address = address;
        this.phones = phone;
        this.contacts = contacts;
    }

    public static class EmployeeBuilder implements IBuilder {
        private String name;
        private String lastName;
        private long dni;
        private Address address;
        private final List<Phone> phone = new ArrayList<>();
        private final List<Contact> contacts = new ArrayList<>();

        public EmployeeBuilder() {
        }

        public EmployeeBuilder setName(String name) {
            this.name = name;
            return this;
        }

        public EmployeeBuilder setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public EmployeeBuilder setDni(long dni) {
            this.dni = dni;
            return this;
        }

        public EmployeeBuilder setAddress(Address address) {
            this.address = address;
            return this;
        }

        public EmployeeBuilder setAddress(String address, String city, String country, long cp) {
            this.address = new Address(address, city, country, cp);
            return this;
        }

        public EmployeeBuilder setPhone(Phone phone) {
            this.phone.add(phone);
            return this;
        }

        public EmployeeBuilder setPhone(String number, String ext, String phoneType) {
            this.phone.add(new Phone(number, ext, phoneType));
            return this;
        }

        public EmployeeBuilder setContact(Contact contact) {
            this.contacts.add(contact);
            return this;
        }

        public EmployeeBuilder setContact(String name, Phone phone, Address address) {
            this.contacts.add(new Contact(name, phone, address));
            return this;
        }

        @Override
        public Employee build() {
            return new Employee(name, lastName, dni, address, phone, contacts);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public long getDni() {
        return dni;
    }

    public void setDni(long dni) {
        this.dni = dni;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public List<Phone> getPhones() {
        return phones;
    }

    public void setPhones(List<Phone> phones) {
        this.phones = phones;
    }

    public List<Contact> getContacts() {
        return contacts;
    }

    public void setContacts(List<Contact> contacts) {
        this.contacts = contacts;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "\n, nombre='" + name + '\'' +
                "\n, apellido='" + lastName + '\'' +
                "\n, dni=" + dni +
                "\n, dirección=" + address +
                "\n, celular=" + phones +
                "\n, contacto=" + contacts +
                "}";
    }
}
