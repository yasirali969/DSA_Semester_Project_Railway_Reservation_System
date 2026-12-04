
package Route;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.sql.*;
import db.ConnectionDb;

public class RouteHashMap {

    private HashMap<Integer, Route> routes;

    public RouteHashMap() {
        routes = new HashMap<>();
    }

    // Load routes from database O(n)
    public void loadRoutes() {

        String query = "SELECT * FROM route";

        try (Connection conn = ConnectionDb.getConnection()) {

            if (conn == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = conn.prepareStatement(query);
                 ResultSet rs = ps.executeQuery()) {

                routes.clear();

                while (rs.next()) {

                    int routeId = rs.getInt("route_id");
                    String routeName = rs.getString("route_name");

                    Route route = new Route(routeId, routeName);

                    routes.put(routeId, route);
                }

                System.out.println("Routes loaded successfully!");
            }

        } catch (SQLException e) {
            System.out.println("Error loading routes: " + e.getMessage());
        }
    }

    // Add route O(1)
    public void addRoute(Route route) {

        String query = "INSERT INTO route (route_id, route_name) VALUES (?, ?)";

        try (Connection conn = ConnectionDb.getConnection()) {

            if (conn == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement ps = conn.prepareStatement(query)) {

                ps.setInt(1, route.getRouteId());
                ps.setString(2, route.getRouteName());

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    routes.put(route.getRouteId(), route);
                    System.out.println("Route added successfully!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error adding route: " + e.getMessage());
        }
    }

    // Search route O(1)
    public Route searchRoute(int routeId) {

        Route route = routes.get(routeId);

        if (route == null) {
            System.out.println("Route not found!");
            return null;
        }

        System.out.println("Route found successfully!");
        return route;
    }

    // Display all routes O(n)
    public void displayAllRoutes() {

        if (routes.isEmpty()) {
            System.out.println("No routes available!");
            return;
        }

        for (Route route : routes.values()) {
            route.displayRoute();
            System.out.println("--------------------");
        }
    }

    // Get all routes for GUI
    public List<Route> getAllRoutes() {

        return new ArrayList<>(routes.values());
    }

    // Update route
    public boolean updateRoute(int routeId, String newRouteName) {

        String query = "UPDATE route SET route_name = ? WHERE route_id = ?";

        try (Connection conn = ConnectionDb.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(query)) {

                ps.setString(1, newRouteName);
                ps.setInt(2, routeId);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    Route route = routes.get(routeId);

                    if (route != null) {
                        route.setRouteName(newRouteName);
                    }

                    System.out.println("Route updated successfully!");
                    return true;
                }

                System.out.println("Route not found!");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Error updating route: " + e.getMessage());
            return false;
        }
    }

    // Delete route O(1) average HashMap operation
    public boolean deleteRoute(int routeId) {

        String query = "DELETE FROM route WHERE route_id = ?";

        try (Connection conn = ConnectionDb.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(query)) {

                ps.setInt(1, routeId);

                int rows = ps.executeUpdate();

                if (rows > 0) {

                    routes.remove(routeId);

                    System.out.println("Route deleted successfully!");
                    return true;
                }

                System.out.println("Route not found!");
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Error deleting route: " + e.getMessage());
            return false;
        }
    }

    // Get stations in a route for GUI
    public List<String[]> getStationsInRoute(int routeId) {

        List<String[]> stations = new ArrayList<>();

        String query = "SELECT s.station_id, s.station_name, s.city, j.station_order "
                + "FROM Junction j "
                + "JOIN station s ON j.station_id = s.station_id "
                + "WHERE j.route_id = ? "
                + "ORDER BY j.station_order";

        try (Connection conn = ConnectionDb.getConnection()) {

            if (conn == null) {
                return stations;
            }

            try (PreparedStatement ps = conn.prepareStatement(query)) {

                ps.setInt(1, routeId);

                try (ResultSet rs = ps.executeQuery()) {

                    while (rs.next()) {

                        String[] station = {
                                String.valueOf(rs.getInt("station_id")),
                                rs.getString("station_name"),
                                rs.getString("city"),
                                String.valueOf(rs.getInt("station_order"))
                        };

                        stations.add(station);
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error getting route stations: " + e.getMessage());
        }

        return stations;
    }

    // Display stations in route - Console
    public void displayStationsInRoute(int routeId) {

        List<String[]> stations = getStationsInRoute(routeId);

        System.out.println("\nStations in Route " + routeId);

        if (stations.isEmpty()) {
            System.out.println("No stations found for this route!");
            return;
        }

        for (String[] station : stations) {

            System.out.println(
                    station[3] + ". "
                    + station[1]
                    + " (" + station[2] + ")"
            );
        }
    }
}
