package tests.api;

import adapters.HouseAdapter;
import dto.api.House;
import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

@Owner("Бессолицын Игорь")
public class HouseTest {

    private HouseAdapter houseAdapter;
    private long createdId;

    @BeforeMethod
    public void setUp() {
        houseAdapter = new HouseAdapter();
    }

    @Test(description = "Создание нового дома с жильцами и парковочными местами")
    @Description("Проверка создания дома: 3 этажа, цена 123124")
    public void createHouse() {
        House house = ApiTestFactory.aHouse()
                .floorCount(3)
                .price(123124)
                .build();
        House rs = houseAdapter.createHouse(house);
        createdId = rs.getId();
        Assert.assertEquals(rs.getPrice(), 123124);
    }

    @Test(description = "Получение информации о созданном доме")
    @Description("Проверка корректности данных дома после создания (ожидаемая цена: 123124)")
    public void getHouse() {
        House house = ApiTestFactory.aHouse()
                .floorCount(3)
                .price(123124)
                .build();
        long id = houseAdapter.createHouse(house).getId();

        House got = houseAdapter.getHouse(id);
        Assert.assertEquals(got.getPrice(), 123124);
    }

    @Test(description = "Обновление информации о доме")
    @Description("Изменение цены дома с 123124 на 99999 и проверка обновления")
    public void updateHouse() {
        House house = ApiTestFactory.aHouse()
                .floorCount(3)
                .price(123124)
                .build();
        long id = houseAdapter.createHouse(house).getId();

        House updated = ApiTestFactory.aHouse()
                .price(99999)
                .build();
        House result = houseAdapter.updateHouse(updated, id);
        Assert.assertEquals(result.getPrice(), 99999);
    }

    @Test(description = "Удаление дома")
    @Description("Проверка удаления созданного дома по ID")
    public void deleteHouse() {
        House house = ApiTestFactory.aHouse()
                .floorCount(3)
                .price(123124)
                .build();
        long id = houseAdapter.createHouse(house).getId();

        houseAdapter.deleteHouse(id);
    }

    @AfterMethod
    public void tearDown() {
        if (createdId != 0) {
            houseAdapter.deleteHouse(createdId);
            createdId = 0;
        }
    }
}