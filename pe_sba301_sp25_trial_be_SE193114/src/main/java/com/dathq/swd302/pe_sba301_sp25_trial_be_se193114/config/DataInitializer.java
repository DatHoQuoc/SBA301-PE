package com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.config;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity.BlindBox;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity.BlindBoxCategory;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.entity.SystemAccount;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.repository.BlindBoxCategoryRepository;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.repository.BlindBoxRepository;
import com.dathq.swd302.pe_sba301_sp25_trial_be_se193114.repository.SystemAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner{

    private final SystemAccountRepository systemAccountRepository;
    private final BlindBoxRepository blindboxRepository;
    private final BlindBoxCategoryRepository blindboxCategoryRepository;

    public DataInitializer(SystemAccountRepository systemAccountRepository, BlindBoxRepository blindboxRepository, BlindBoxCategoryRepository blindboxCategoryRepository) {
        this.systemAccountRepository = systemAccountRepository;
        this.blindboxRepository = blindboxRepository;
        this.blindboxCategoryRepository = blindboxCategoryRepository;
    }


    @Override
    public void run(String... args) throws Exception {
//         if (systemAccountRepository.count() == 0) {
//            SystemAccount acc1 = new SystemAccount(null, "adminsys", "admin@blindboxes.vn", "@2", 1, true);
//            SystemAccount acc2 = new SystemAccount(null, "johndoe", "john@blindboxes.vn", "@2", 4, true);
//            SystemAccount acc3 = new SystemAccount(null, "modmichel", "michel@blindboxes.vn", "@2", 2, true);
//            SystemAccount acc4 = new SystemAccount(null, "vanvan", "vanavan@blindboxes.vn", "@2", 4, false);
//            SystemAccount acc5 = new SystemAccount(null, "devops", "dev@blindboxes.vn", "@2", 3, true);
//
//            systemAccountRepository.save(acc1);
//            systemAccountRepository.save(acc2);
//            systemAccountRepository.save(acc3);
//            systemAccountRepository.save(acc4);
//            systemAccountRepository.save(acc5);
//        }
//
//        if (blindboxCategoryRepository.count() == 0) {
//            BlindBoxCategory cat1 = new BlindBoxCategory(null, "Fantasy", "Mystical creatures, wizards, and legendary beings.", "Common to Ultra Rare", "$10 - $60");
//            BlindBoxCategory cat2 = new BlindBoxCategory(null, "Gaming", "Blind boxes featuring characters from popular video games.", "Common to Epic", "$25 - $70");
//            BlindBoxCategory cat3 = new BlindBoxCategory(null, "Sci-Fi", "Space, futuristic themes, and robotic collectibles.", "Rare to Legendary", "$30 - $80");
//            BlindBoxCategory cat4 = new BlindBoxCategory(null, "Anime", "Popular anime characters and themed mystery figures.", "Common to Legendary", "$15 - $100");
//            BlindBoxCategory cat5 = new BlindBoxCategory(null, "Steampunk", "Victorian-era inspired mechanical and fantasy figures.", "Rare to Epic", "$100 - $190");
//
//            blindboxCategoryRepository.save(cat1);
//            blindboxCategoryRepository.save(cat2);
//            blindboxCategoryRepository.save(cat3);
//            blindboxCategoryRepository.save(cat4);
//            blindboxCategoryRepository.save(cat5);
//        }
//
//        if (blindboxRepository.count() == 0) {
//            BlindBox box1 = new BlindBox(null, "Mystic Creatures Series 1", 1, "Rare", new BigDecimal("29.99"), LocalDate.of(2024, 1, 15), 150, null);
//            BlindBox box2 = new BlindBox(null, "Cyberpunk Warriors", 2, "Ultra Rare", new BigDecimal("49.99"), LocalDate.of(2023, 11, 20), 75, null);
//            BlindBox box3 = new BlindBox(null, "Fantasy Legends", 1, "Common", new BigDecimal("19.99"), LocalDate.of(2024, 2, 10), 200, null);
//            BlindBox box4 = new BlindBox(null, "Space Explorers", 3, "Epic", new BigDecimal("59.99"), LocalDate.of(2023, 12, 5), 50, null);
//            BlindBox box5 = new BlindBox(null, "Neon Anime Stars", 4, "Legendary", new BigDecimal("99.99"), LocalDate.of(2024, 3, 1), 25, null);
//            BlindBox box6 = new BlindBox(null, "Retro Arcade Heroes", 2, "Common", new BigDecimal("24.99"), LocalDate.of(2024, 1, 30), 180, null);
//            BlindBox box7 = new BlindBox(null, "Mythical Beasts Collection", 1, "Ultra Rare", new BigDecimal("54.99"), LocalDate.of(2023, 10, 10), 60, null);
//            BlindBox box8 = new BlindBox(null, "Superhero Legends", 3, "Rare", new BigDecimal("39.99"), LocalDate.of(2024, 2, 20), 120, null);
//            BlindBox box9 = new BlindBox(null, "Steampunk Adventurers", 2, "Epic", new BigDecimal("69.99"), LocalDate.of(2023, 12, 15), 40, null);
//            BlindBox box10 = new BlindBox(null, "Kawaii Anime Pets", 4, "Common", new BigDecimal("14.99"), LocalDate.of(2024, 3, 5), 250, null);
//
//            blindboxRepository.save(box1);
//            blindboxRepository.save(box2);
//            blindboxRepository.save(box3);
//            blindboxRepository.save(box4);
//            blindboxRepository.save(box5);
//            blindboxRepository.save(box6);
//            blindboxRepository.save(box7);
//            blindboxRepository.save(box8);
//            blindboxRepository.save(box9);
//            blindboxRepository.save(box10);
        //}
    }
}
