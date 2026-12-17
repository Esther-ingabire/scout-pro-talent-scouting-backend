package rw.ac.auca.scoutprotalentscouting.service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import rw.ac.auca.scoutprotalentscouting.model.Zone;
import rw.ac.auca.scoutprotalentscouting.repository.ScoutRepository;
import rw.ac.auca.scoutprotalentscouting.repository.ZoneRepository;

@Service
public class ZoneService {

    @Autowired
    private ZoneRepository zoneRepo;

    @Autowired
    private ScoutRepository scoutRepo;

    public String saveZone(Zone zone){
        if(zoneRepo.existsByZoneNumber(zone.getZoneNumber())){
            return "A zone with that number already exists";
        }
        zoneRepo.save(zone);
        return "Zone saved successfully";
    }

    public List<Zone> getAllZones(){
        return zoneRepo.findAll();
    }

    public Zone getZoneById(UUID id){
        return zoneRepo.findById(id).orElse(null);
    }

    public String updateZone(UUID id, Zone newData){
        Zone existing = zoneRepo.findById(id).orElse(null);
        if(existing == null){
            return "The zone with that id does not exist";
        }
        if(existing.getZoneNumber() != newData.getZoneNumber() && zoneRepo
    .existsByZoneNumber(newData .getZoneNumber())){
        return "A zone with that number already exists";
    }
        existing.setZoneNumber(newData.getZoneNumber());
        existing.setName(newData.getName());
        zoneRepo.save(existing);
        return "Zone updated successfully";
    }

    public String deleteZone(UUID id){
        Zone zone = zoneRepo.findById(id).orElse(null);
        if(zone == null){
            return "The zone with that id does not exist";

        }
        if(scoutRepo.existsByZone(zone)){
            return "That zone has a scout, move the scout first";
        }
        zoneRepo.deleteById(id);
        return "Zone deleted successfully";
    }

    public List<Zone> findFreeZones(){
        return zoneRepo.findFreeZones();
    }

}
