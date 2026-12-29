# Useful-Android-Apps
# EnerPulse
### Oil & Gas Market Prices — Android Application

**EnerPulse** is an Android application developed in Java that retrieves and displays energy market price data, including crude oil, natural gas, propane, and LNG-related indicators.


<img width="1254" height="1254" alt="GasOil" src="https://github.com/user-attachments/assets/8f396505-bdce-44b7-8311-99dd23cddc77" />



The application connects to the **Federal Reserve Economic Data (FRED) API** to retrieve economic observations in JSON format and display the latest available values.

### Features
- Retrieves energy market data from FRED.
- Displays selected oil and gas price indicators.
- Parses JSON responses and extracts the latest available observations.
- Uses asynchronous API requests to keep network operations off the main UI thread.
- Provides a simple interface for monitoring energy prices.

### Technologies
- **Java:** Application logic, API communication, callbacks, and data handling.
- **XML:** Android layouts and UI resource definitions.
- **Retrofit:** HTTP requests and REST API integration.
- **Gson:** JSON deserialization into Java objects.
- **Android SDK:** Application lifecycle and UI components.

### Data Source
- [FRED API — Federal Reserve Bank of St. Louis](https://fred.stlouisfed.org/docs/api/fred/)

The application uses the FRED `series/observations` endpoint.

### Getting Started
1. Download the project folder.
2. Open it using your preferred Android development IDE.
3. Configure your own FRED API key.
4. Build and run the application.

Android Studio is not essential; other IDEs that support Android development can also be used.

### Project Vision
EnerPulse is an introductory project exploring how economic data can be retrieved from remote servers and presented through a mobile application.

With further development, it could become a useful energy-market monitoring platform, helping users follow price movements, compare energy indicators, understand market trends, and make more informed decisions.

**The broader goal is to explore how data travels across networks, from your router to remote servers, and how applications communicate with those servers to retrieve and process information.**


<p align="center">
  <img src="https://github.com/user-attachments/assets/a5ff43fe-9031-46bc-852e-413c78c2bcc2" width="45%" alt="Dark Mode"/>
  <img src="https://github.com/user-attachments/assets/9bdbe333-43a0-4bd4-9a02-1dfa59ed1624" width="45%" alt="Light Mode"/>
</p>


## Understanding Global Oil & Gas Markets

Oil and natural gas are among the most important commodities in the global economy. They power transportation, industries, electricity generation, and heating. Their prices influence production costs, international trade, inflation, and national economies.

### What Determines Energy Prices?

Oil and gas prices are mainly influenced by:

- **Supply and Demand:** Higher demand or reduced production generally pushes prices upward.
- **Geopolitical Events:** Wars, sanctions, political instability, and trade restrictions can disrupt supply.
- **OPEC and OPEC+:** Production policies and output targets can influence global oil supply.
- **Economic Growth:** Industrial expansion and transportation activity increase energy consumption.
- **Weather and Seasonality:** Cold winters and extreme weather can increase natural gas demand.
- **Transportation and Storage:** Shipping costs, pipelines, infrastructure, and available storage affect regional prices.
- **Currency and Financial Markets:** Since energy commodities are commonly priced in US dollars, exchange rates and market expectations also matter.

### Major Global Energy Players

Some of the most influential countries in the energy trade include:

- **United States:** A major oil and natural gas producer, exporter, and LNG supplier.
- **Saudi Arabia:** One of the world's leading oil producers and exporters, with significant influence through OPEC.
- **Russia:** A major oil and natural gas producer and international energy supplier.
- **China:** One of the largest energy consumers and a major importer of oil and natural gas.
- **Qatar:** A leading LNG exporter.
- **United Arab Emirates:** A major oil producer and exporter.
- **Australia:** One of the world's major LNG exporters.
- **Canada:** A major oil and natural gas producer and exporter.

### Energy Indicators Tracked by EnerPulse

The application follows several important energy-related indicators:

**1. Crude Oil Benchmarks**
- **Brent Crude:** An international benchmark used to price a large share of globally traded crude oil.
- **WTI (West Texas Intermediate):** A major US crude oil benchmark, particularly relevant to the North American market.
- **Dubai Crude:** A regional benchmark used in pricing Middle Eastern crude exports, particularly to Asian markets.

**2. Natural Gas**
- **US Natural Gas (Henry Hub):** A major US natural gas pricing benchmark, widely used in American gas markets.

**3. Propane**
- **Mont Belvieu Propane:** A major US propane pricing reference, associated with the Gulf Coast trading and storage hub.

**4. Other Energy Indicators**
- **US Regular Gasoline:** A measure of average regular gasoline prices in the United States.
- **Japan Natural Gas Import Price:** An indicator of the price of natural gas imported by Japan, reflecting international gas market conditions.

*Note: These indicators represent different commodities, markets, and pricing methodologies. They should not be interpreted as directly interchangeable prices. Their reporting frequencies and units may also differ.*

### Why Monitor These Markets?

Understanding oil and gas prices helps individuals, researchers, students, and businesses follow global economic developments.

Energy prices can provide valuable insight into geopolitical tensions, industrial activity, international trade, and changes in global demand. Monitoring these indicators is therefore an important step toward understanding the wider energy economy.


### Disclaimer

This project was primarily developed for educational and technical purposes, with a focus on learning API integration, HTTP requests, JSON parsing, and data retrieval in Android applications.

Oil and gas prices were chosen as a practical example because they provide an interesting way to explore real-world APIs and understand how applications communicate with remote data services.

**This application is not intended to be a professional financial or energy-market reference. Do not rely on it for trading, investment decisions, or obtaining real-time market prices.**


---

**I Made it on 20/07/2026**
