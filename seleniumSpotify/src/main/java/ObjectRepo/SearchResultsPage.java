package ObjectRepo;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import GenericLibraries.WebDriverUtility;

public class SearchResultsPage {

    private static final By SONG_ROWS = By.xpath("//div[@data-testid='tracklist-row']");
    private static final By SONG_NAME = By.xpath(".//a[contains(@href,'/track/')]");
    private static final By artist = By.xpath(".//a[contains(@href,'/artist/')]");
    private static final Pattern DURATION = Pattern.compile("^\\d{1,2}:\\d{2}$");

    private final WebDriverUtility webUtil;

    public SearchResultsPage(WebDriver driver) {
        this.webUtil = new WebDriverUtility(driver);
    }

    public List<List<String>> getTopSongs(int count) {
        List<WebElement> rows = webUtil.waitForMinElements(SONG_ROWS, count);
        List<List<String>> songs = new ArrayList<>();

        for (int i = 0; i < count; i++) {
            WebElement row = rows.get(i);
            List<String> song = new ArrayList<>();
            song.add(row.findElement(SONG_NAME).getText().trim());
            song.add(joinArtists(row.findElements(artist)));
            song.add(extractDuration(row.getText()));
            songs.add(song);
        }
        return songs;
    }

    private String joinArtists(List<WebElement> links) {
        List<String> names = new ArrayList<>();
        for (WebElement a : links) {
            String t = a.getText().trim();
            if (!t.isEmpty() && !names.contains(t)) {
                names.add(t);
            }
        }
        return String.join(", ", names);
    }

    private String extractDuration(String rowText) {
        for (String line : rowText.split("\\R")) {
            Matcher m = DURATION.matcher(line.trim());
            if (m.matches()) {
                return line.trim();
            }
        }
        return "";
    }

		public void openSongsTab() {
		    webUtil.click(By.xpath("//a[contains(@href,'/tracks')]//span[text()='Songs']"));
		    webUtil.waitForMinElements(SONG_ROWS, 1);
		}	
		
	}
