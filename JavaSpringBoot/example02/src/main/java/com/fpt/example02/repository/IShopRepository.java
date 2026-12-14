package com.fpt.example02.repository;

import com.fpt.example02.entities.ShopData;
import java.util.function.Function;

public interface IShopRepository {
    ShopData read();
    <T> T update(Function<ShopData, T> change);
}
