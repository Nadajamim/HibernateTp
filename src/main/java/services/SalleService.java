package services;

import dao.IDao;
import entities.Salle;
import entities.Machine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SalleService implements IDao<Salle> {
    // In-memory database for Salle objects
    private static final Map<Integer, Salle> salles = new HashMap<>();
    private static int nextId = 1;

    @Override
    public boolean create(Salle o) {
        try {
            // Set ID if not already set
            if (o.getId() == 0) {
                o.setId(nextId++);
            }

            // Save to in-memory map
            salles.put(o.getId(), o);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(Salle o) {
        try {
            // Remove from in-memory map
            salles.remove(o.getId());
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(Salle o) {
        try {
            // Update in in-memory map
            salles.put(o.getId(), o);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public Salle findById(int id) {
        try {
            // Get from in-memory map
            return salles.get(id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override
    public List<Salle> findAll() {
        try {
            // Return all values from in-memory map
            return new ArrayList<>(salles.values());
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
