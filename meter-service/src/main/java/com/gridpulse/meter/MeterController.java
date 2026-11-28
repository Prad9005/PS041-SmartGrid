package com.gridpulse.meter;
import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/meters") public class MeterController { private final MeterReadingRepository repo; public MeterController(MeterReadingRepository repo){this.repo=repo;}
 @PostMapping("/readings") public MeterReading add(@RequestBody MeterReading reading){ if(reading.getMeterId()==null||reading.getMeterId().isBlank()) throw new IllegalArgumentException("meterId is required"); if(reading.getReadingKwh()<0) throw new IllegalArgumentException("readingKwh cannot be negative"); return repo.save(reading); }
 @GetMapping("/readings") public List<MeterReading> all(){return repo.findAll();}
 @GetMapping("/{meterId}/readings") public List<MeterReading> byMeter(@PathVariable String meterId){return repo.findByMeterIdOrderByRecordedAtAsc(meterId);}
}
