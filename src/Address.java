public record Address(String city, String street, int house, int floor){

    public Address{
        city = requireText(city, "Город");
        street = requireText(street, "Улица");
        if (house <= 0)
            throw new IllegalArgumentException("Номер дома должен быть положительным числом");
        if (floor <= 0)
            throw new IllegalArgumentException("Количество этажей должно быть положительным числом");
    }

    private static String requireText(String value, String name){
        if(value == null || value.isBlank())
            throw new IllegalArgumentException(name + " не может быть пустым");
        return value.trim();
    }

    public String getFullAddress() {return city + ", ул. " + street + ", д. " + house; }
}

