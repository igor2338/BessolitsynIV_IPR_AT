package tests.api;

import adapters.HouseAdapter;
import dto.api.House;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.Assert;
import org.testng.annotations.Test;

@Owner("Бессолицын Игорь")
public class HouseTest {

    long id;
    private HouseAdapter houseAdapter = new HouseAdapter();

    @Test(priority = 1,
            description = "Создание нового дома с жильцами и парковочными местами")
    @Description("Проверка создания дома с параметрами: 3 этажа, цена 123124, " +
            "2 парковочных места (1 теплое), 1 жилец (Tom O`Nil, 44 года)")
    public void createHouse() {

        House house = ApiTestFactory.aHouse()
                .floorCount(3)
                .price(123124)
                .build();
        House rs = houseAdapter.createHouse(house);
        id = rs.getId();
        Assert.assertEquals(rs.getPrice(), 123124);
    }

    @Test(priority = 2,
            description = "Получение информации о созданном доме")
    @Description("Проверка корректности данных дома после создания (ожидаемая цена: 123124)")
    public void getHouse() {
        HouseAdapter houseAdapter = new HouseAdapter();
        House house = houseAdapter.getHouse(id);
        Assert.assertEquals(house.getPrice(), 123124);
    }

    @Test(priority = 3,
            description = "Обновление информации о доме")
    @Description("Изменение цены дома с 123124 на 99999 и проверка обновления")
    public void updateHouse() {
        House house = ApiTestFactory.aHouse()
                .price(99999)
                .build();
        House update = houseAdapter.updateHouse(house, id);
        Assert.assertEquals(update.getPrice(), 99999);
    }

    @Test(priority = 4,
            description = "Удаление дома")
    @Description("Проверка удаления созданного дома по ID")
    public void deleteHouse() {
        HouseAdapter houseAdapter = new HouseAdapter();
        houseAdapter.deleteHouse(id);
    }

}
