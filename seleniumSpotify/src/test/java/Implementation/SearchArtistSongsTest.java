package Implementation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import GenericLibraries.ExcelUtility;
import GenericLibraries.PropertyUtility;
import ObjectRepo.HomePage;
import ObjectRepo.SearchResultsPage;


public class SearchArtistSongsTest extends GenericLibraries.BaseTest {

	private final String excelPath = PropertyUtility.get("excelPath");
	private final String sheetName = PropertyUtility.get("sheetName");
	private final int songCount = PropertyUtility.getInt("songCount");

    private List<List<String>> scrapedSongs;

    @Test(priority = 1)
    public void searchArtistAndStoreTopSongsInExcel() {
        HomePage home = new HomePage(driver);
        home.searchFor(PropertyUtility.get("artist2"));

        SearchResultsPage results = new SearchResultsPage(driver);
        scrapedSongs = results.getTopSongs(songCount);

        Assert.assertEquals(scrapedSongs.size(), songCount, "Unexpected number of songs scraped");

        List<String> headers = Arrays.asList("S.No", "Song Name", "Artist", "Duration");
        List<List<String>> rows = new ArrayList<>();
        for (int i = 0; i < scrapedSongs.size(); i++) {
            List<String> row = new ArrayList<>();
            row.add(String.valueOf(i + 1));
            row.addAll(scrapedSongs.get(i));
            rows.add(row);
        }

        new ExcelUtility(excelPath).writeTable(sheetName, headers, rows);
        System.out.println("Stored " + rows.size() + " songs in " + excelPath);
    }

    @Test(priority = 2, dependsOnMethods = "searchArtistAndStoreTopSongsInExcel")
    public void readSongsFromExcelAndVerify() {
        ExcelUtility excel = new ExcelUtility(excelPath);

        Assert.assertEquals(excel.getRowCount(sheetName), songCount, "Row count in Excel mismatch");

        System.out.println("---- Songs read from Excel ----");
        for (int r = 1; r <= songCount; r++) {
            String songName = excel.getCellData(sheetName, r, 1);
            String artist = excel.getCellData(sheetName, r, 2);
            String duration = excel.getCellData(sheetName, r, 3);
            System.out.println(r + ". " + songName + " | " + artist + " | " + duration);

            Assert.assertEquals(songName, scrapedSongs.get(r - 1).get(0), "Song name mismatch at row " + r);
        }
    }

    @Test(priority = 3)
    public void storeAllSongsInExcel() {
        driver.get(PropertyUtility.get("url"));
        webUtil.waitForPageLoad();

        new HomePage(driver).searchFor(PropertyUtility.get("artist"));

        SearchResultsPage results = new SearchResultsPage(driver);
        results.openSongsTab();
        List<List<String>> songs = results.getTopSongs(20);   // change 20 for more/fewer songs

        List<String> headers = Arrays.asList("S.No", "Song Name", "Artist", "Duration");
        List<List<String>> rows = new ArrayList<>();
        for (int i = 0; i < songs.size(); i++) {
            List<String> row = new ArrayList<>();
            row.add(String.valueOf(i + 1));
            row.addAll(songs.get(i));
            rows.add(row);
        }

        new ExcelUtility("./test-data/ScrapedSongs.xlsx").writeTable("Songs", headers, rows);
        System.out.println("Stored " + rows.size() + " songs for " + PropertyUtility.get("artist"));
    }
}