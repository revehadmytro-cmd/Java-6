package ua.repository;

import ua.model.Property;

public class PropertyRepository extends GenericRepository<Property> {
    public PropertyRepository() {
        super(Property::getAddress);
    }
}