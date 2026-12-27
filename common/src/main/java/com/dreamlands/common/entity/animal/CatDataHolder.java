package com.dreamlands.common.entity.animal;

public interface CatDataHolder {

    CatData getCatData();

    void setCatData(CatData data);

    default CatType getVariant() {
        return this.getCatData().type();
    }

    default void setVariant(CatType type) {
        this.setCatData(this.getCatData().setType(type));
    }

}