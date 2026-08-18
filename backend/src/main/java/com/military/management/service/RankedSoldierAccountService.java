package com.military.management.service;

import com.military.management.model.RankedSoldierAccountEntity;
import com.military.management.repository.RankedSoldierAccountRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

@Service
public class RankedSoldierAccountService {

    private static final Map<String, Integer> RANK_DISTRIBUTION = Map.of(
            "SUPER ADMINISTRATOR", 1,
            "COMMANDING OFFICER", 3,
            "LOGISTICS OFFICER", 7,
            "WAREHOUSE OFFICER", 15,
            "MAINTENANCE OFFICER", 24,
            "UNIT OFFICER", 40,
            "SOLDIER", 60
    );

    private static final Map<String, String> RANK_BASE_USERNAME = Map.of(
            "SUPER ADMINISTRATOR", "super-admin",
            "COMMANDING OFFICER", "commanding-officer",
            "LOGISTICS OFFICER", "logistics-officer",
            "WAREHOUSE OFFICER", "warehouse-officer",
            "MAINTENANCE OFFICER", "maintenance-officer",
            "UNIT OFFICER", "unit-officer",
            "SOLDIER", "soldier"
    );

    private static final Map<String, String> RANK_BASE_POST = Map.of(
            "SUPER ADMINISTRATOR", "HQ Command Center",
            "COMMANDING OFFICER", "Operations Command",
            "LOGISTICS OFFICER", "Supply Corridor",
            "WAREHOUSE OFFICER", "Central Warehouse",
            "MAINTENANCE OFFICER", "Repair Bay",
            "UNIT OFFICER", "Field Unit HQ",
            "SOLDIER", "Forward Outpost"
    );

    private static final List<String> DEPLOYMENT_BASES = List.of(
            "Base Echo",
            "Base Falcon",
            "Base Spartan",
            "Outpost Zulu",
            "Camp Ironclad",
            "Forward Base Delta",
            "Depot Nova",
            "Station Omega"
    );

    private static final Map<String, List<String>> RANK_INVENTORY_POOL = Map.of(
            "SUPER ADMINISTRATOR", List.of(
                    "Secure console", "Encrypted comms", "Priority override key", "Command backup battery",
                    "M9 Pistol x1", "M67 Grenade x2", "Operational briefcase", "Tactical command tablet"),
            "COMMANDING OFFICER", List.of(
                    "Operations tablet", "Field laptop", "Satellite beacon", "Encrypted headset",
                    "M4 Carbine x2", "M9 Pistol x1", "M18 Smoke Grenade x3", "Command helmet"),
            "LOGISTICS OFFICER", List.of(
                    "Supply manifest", "Resupply checklist", "Pallet scanner", "Cargo manifest",
                    "M4 Carbine x1", "M67 Grenade x4", "Ammo crate", "Logistics tablet"),
            "WAREHOUSE OFFICER", List.of(
                    "Warehouse key", "Portable scanner", "RFID reader", "Storage map",
                    "M9 Pistol x1", "Ammunition box", "Forklift pass", "Inventory tags"),
            "MAINTENANCE OFFICER", List.of(
                    "Toolkit", "Diagnostic tablet", "Spare rotor", "Lubricant kit",
                    "M4 Carbine x1", "Flashbang x2", "Safety goggles", "Repair manual"),
            "UNIT OFFICER", List.of(
                    "Field notebook", "Ration packs", "Signal flares", "Compass kit",
                    "M4 Carbine x2", "M67 Grenade x3", "Tactical vest", "Binoculars"),
            "SOLDIER", List.of(
                    "M4 Rifle x1", "M9 Pistol x1", "M67 Grenade x2", "Body armor",
                    "Night-vision goggles", "Ammunition pack", "First aid kit", "Camouflage paint")
    );

    private static final Random RANDOM = new Random(24317);

    private final RankedSoldierAccountRepository repository;

    public RankedSoldierAccountService(RankedSoldierAccountRepository repository) {
        this.repository = repository;
    }

    public List<RankedSoldierAccount> ensureRankedSoldierAccounts() {
        List<RankedSoldierAccount> generated = generateRankedSoldierAccounts();
        repository.saveAll(generated.stream().map(this::toEntity).toList());
        return new ArrayList<>(generated);
    }

    public List<RankedSoldierAccount> generateRankedSoldierAccounts() {
        List<RankedSoldierAccount> coreAccounts = List.of(
                new RankedSoldierAccount("super-admin", "SUPER ADMINISTRATOR", "HQ Command Center", "superadmin123",
                buildInventory("SUPER ADMINISTRATOR", 1, List.of("Secure console", "Encrypted comms", "Emergency seal", "Command backup battery"))),
                new RankedSoldierAccount("commanding-officer", "COMMANDING OFFICER", "Operations Command", "commanding123",
                buildInventory("COMMANDING OFFICER", 1, List.of("Operations tablet", "Field laptop", "Portable generator", "Satellite beacon"))),
                new RankedSoldierAccount("logistics-officer", "LOGISTICS OFFICER", "Supply Corridor", "logistics123",
                buildInventory("LOGISTICS OFFICER", 1, List.of("Cargo pallets", "Fuel drums", "Portable freezer", "Supply manifest"))),
                new RankedSoldierAccount("warehouse-officer", "WAREHOUSE OFFICER", "Central Warehouse", "warehouse123",
                buildInventory("WAREHOUSE OFFICER", 1, List.of("Warehouse key", "Portable scanner", "Inventory tags", "RFID reader"))),
                new RankedSoldierAccount("maintenance-officer", "MAINTENANCE OFFICER", "Repair Bay", "maintenance123",
                buildInventory("MAINTENANCE OFFICER", 1, List.of("Toolkit", "Drone battery", "Diagnostic tablet", "Spare rotor"))),
                new RankedSoldierAccount("unit-officer", "UNIT OFFICER", "Field Unit HQ", "unit123",
                buildInventory("UNIT OFFICER", 1, List.of("Field notebook", "Ration packs", "Signal flares", "Compass kit"))),
                new RankedSoldierAccount("soldier", "SOLDIER", "Forward Outpost", "soldier123",
                buildInventory("SOLDIER", 1, List.of("Uniform set", "Water ration", "Toolbox", "Night-vision goggles")))
        );

        List<RankedSoldierAccount> accounts = new ArrayList<>(coreAccounts);

        for (Map.Entry<String, Integer> entry : RANK_DISTRIBUTION.entrySet()) {
            String rank = entry.getKey();
            int requiredCount = entry.getValue();
            int existingCount = (int) accounts.stream().filter(account -> rank.equals(account.getRank())).count();
            for (int index = existingCount + 1; index <= requiredCount; index++) {
                String username = RANK_BASE_USERNAME.get(rank) + "-" + index;
                String post = RANK_BASE_POST.get(rank) + " #" + index;
                String password = username + "123";
                List<String> inventory = generateInventory(rank, index);
                accounts.add(new RankedSoldierAccount(username, rank, post, password, inventory));
            }
        }

        // Add additional lower-rank soldiers to reach a total of 150 accounts with increasing counts by rank
        int currentTotal = accounts.size();
        int targetTotal = 150;
        while (currentTotal < targetTotal) {
            addAdditionalSoldier(accounts);
            currentTotal = accounts.size();
        }

        return accounts;
    }

    private void addAdditionalSoldier(List<RankedSoldierAccount> accounts) {
        int soldierCount = (int) accounts.stream().filter(account -> "SOLDIER".equals(account.getRank())).count();
        String username = "soldier-" + (soldierCount + 1);
        String post = "Forward Outpost #" + (soldierCount + 1);
        String password = username + "123";
        accounts.add(new RankedSoldierAccount(username, "SOLDIER", post, password, generateInventory("SOLDIER", soldierCount + 1)));
    }

    private List<String> generateInventory(String rank, int index) {
        List<String> pool = RANK_INVENTORY_POOL.getOrDefault(rank, List.of("Standard issue kit", "Field rations", "Personal effects"));
        return buildInventory(rank, index, pool);
    }

    private List<String> buildInventory(String rank, int index, List<String> extras) {
        List<String> inventory = new ArrayList<>();
        inventory.add(getWeaponForRank(rank, index));
        inventory.add(getGrenadeForRank(rank, index));
        inventory.add(getVestForRank(rank, index));
        inventory.add(getMedicalKitForRank(rank, index));

        for (String item : extras) {
            if (inventory.size() >= 8) {
                break;
            }
            if (!inventory.contains(item)) {
                inventory.add(item);
            }
        }

        inventory.add(getDeploymentStatus(rank, index));
        inventory.add(getAssignedBase(index));
        return inventory;
    }

    private String getWeaponForRank(String rank, int index) {
        return switch (rank) {
            case "SUPER ADMINISTRATOR" -> "M9 Pistol x1";
            case "COMMANDING OFFICER" -> index % 2 == 0 ? "M4 Carbine x1" : "M9 Pistol x1";
            case "LOGISTICS OFFICER" -> "M4 Carbine x1";
            case "WAREHOUSE OFFICER" -> "M9 Pistol x1";
            case "MAINTENANCE OFFICER" -> "M4 Carbine x1";
            case "UNIT OFFICER" -> "M4 Carbine x2";
            default -> "M4 Rifle x1";
        };
    }

    private String getGrenadeForRank(String rank, int index) {
        return switch (rank) {
            case "SUPER ADMINISTRATOR" -> "M67 Grenade x2";
            case "COMMANDING OFFICER" -> "M18 Smoke Grenade x3";
            case "LOGISTICS OFFICER" -> "M67 Grenade x4";
            case "WAREHOUSE OFFICER" -> "M18 Smoke Grenade x2";
            case "MAINTENANCE OFFICER" -> "Flashbang x2";
            case "UNIT OFFICER" -> "M67 Grenade x3";
            default -> "M67 Grenade x2";
        };
    }

    private String getVestForRank(String rank, int index) {
        return switch (rank) {
            case "SUPER ADMINISTRATOR" -> "Tactical vest x1";
            case "COMMANDING OFFICER" -> "Command vest x1";
            case "LOGISTICS OFFICER" -> "Load-bearing vest x1";
            case "WAREHOUSE OFFICER" -> "Protective vest x1";
            case "MAINTENANCE OFFICER" -> "Maintenance vest x1";
            case "UNIT OFFICER" -> "Tactical vest x1";
            default -> "Body armor x1";
        };
    }

    private String getMedicalKitForRank(String rank, int index) {
        return switch (rank) {
            case "WAREHOUSE OFFICER", "UNIT OFFICER", "SOLDIER" -> "Medical kit x1";
            case "LOGISTICS OFFICER" -> "Field medical kit x1";
            case "MAINTENANCE OFFICER" -> "First aid kit x1";
            default -> "Medical kit x1";
        };
    }

    private String getDeploymentStatus(String rank, int index) {
        String[] statuses = {"Active Duty", "Standby", "On Leave", "Field Rotation", "Maintenance Hold", "Training Detail"};
        return "Status: " + statuses[(index + RANDOM.nextInt(statuses.length)) % statuses.length];
    }

    private String getAssignedBase(int index) {
        return "Base: " + DEPLOYMENT_BASES.get((index + RANDOM.nextInt(DEPLOYMENT_BASES.size())) % DEPLOYMENT_BASES.size());
    }

    public List<RankedSoldierAccount> getAllAccounts() {
        List<RankedSoldierAccount> accounts = repository.findAll().stream().map(this::toDomain).toList();
        if (accounts.isEmpty()) {
            return ensureRankedSoldierAccounts();
        }
        return new ArrayList<>(accounts);
    }

    public Optional<RankedSoldierAccount> getAccountByUsername(String username) {
        return repository.findByUsername(username).map(this::toDomain).or(() -> {
            List<RankedSoldierAccount> accounts = getAllAccounts();
            return accounts.stream()
                    .filter(account -> username != null && username.equals(account.getUsername()))
                    .findFirst();
        });
    }

    public boolean canViewInventory(RankedSoldierAccount viewer, RankedSoldierAccount target) {
        if (viewer == null || target == null) {
            return false;
        }
        return rankLevel(viewer.getRank()) <= rankLevel(target.getRank());
    }

    public boolean canModifyInventory(RankedSoldierAccount viewer, RankedSoldierAccount target) {
        if (viewer == null || target == null) return false;
        if (viewer.getUsername() != null && viewer.getUsername().equals(target.getUsername())) return true;
        return rankLevel(viewer.getRank()) < rankLevel(target.getRank());
    }

    private int rankLevel(String rank) {
        return switch (rank.toUpperCase()) {
            case "SUPER ADMINISTRATOR" -> 1;
            case "COMMANDING OFFICER" -> 2;
            case "LOGISTICS OFFICER" -> 3;
            case "WAREHOUSE OFFICER" -> 4;
            case "MAINTENANCE OFFICER" -> 5;
            case "UNIT OFFICER" -> 6;
            case "SOLDIER" -> 7;
            default -> 99;
        };
    }

    public List<RankedSoldierAccount> getVisibleAccountsFor(RankedSoldierAccount viewer) {
        return getAllAccounts().stream()
                .filter(target -> canViewInventory(viewer, target))
                .sorted(Comparator.comparing(
                        account -> account == null ? "" : account.getRank(),
                        Comparator.nullsLast((left, right) ->
                                (left == null ? "" : left).compareTo(right == null ? "" : right))
                ))
                .toList();
    }

    public boolean updateInventory(String username, List<String> newInventory) {
        var entityOpt = repository.findByUsername(username);
        if (entityOpt.isEmpty()) {
            // try seeding
            ensureRankedSoldierAccounts();
            entityOpt = repository.findByUsername(username);
            if (entityOpt.isEmpty()) return false;
        }
        RankedSoldierAccountEntity entity = entityOpt.get();
        entity.setInventory(newInventory == null ? List.of() : newInventory);
        repository.save(entity);
        return true;
    }

    public boolean addInventoryItem(String username, String item) {
        if (item == null || item.isBlank()) return false;
        var entityOpt = repository.findByUsername(username);
        if (entityOpt.isEmpty()) {
            ensureRankedSoldierAccounts();
            entityOpt = repository.findByUsername(username);
            if (entityOpt.isEmpty()) return false;
        }
        RankedSoldierAccountEntity entity = entityOpt.get();
        List<String> inv = new ArrayList<>(entity.getInventory());
        inv.add(item);
        entity.setInventory(inv);
        repository.save(entity);
        return true;
    }

    public boolean removeInventoryItem(String username, String item) {
        if (item == null || item.isBlank()) return false;
        var entityOpt = repository.findByUsername(username);
        if (entityOpt.isEmpty()) return false;
        RankedSoldierAccountEntity entity = entityOpt.get();
        List<String> inv = new ArrayList<>(entity.getInventory());
        boolean removed = inv.remove(item);
        if (!removed) return false;
        entity.setInventory(inv);
        repository.save(entity);
        return true;
    }

    private RankedSoldierAccountEntity toEntity(RankedSoldierAccount account) {
        return new RankedSoldierAccountEntity(
                account.getPersonnelId(),
                account.getUsername(),
                account.getRank(),
                account.getPost(),
                account.getPassword(),
                account.getInventory()
        );
    }

    private RankedSoldierAccount toDomain(RankedSoldierAccountEntity entity) {
        return new RankedSoldierAccount(
                entity.getPersonnelId() == null ? buildPersonnelId(entity.getUsername()) : entity.getPersonnelId(),
                entity.getUsername(),
                entity.getRank(),
                entity.getPost(),
                entity.getPassword(),
                entity.getInventory()
        );
    }

    private String buildPersonnelId(String username) {
        return "PERS-" + (username == null ? "UNKNOWN" : username.toUpperCase().replaceAll("[^A-Z0-9]+", "-"));
    }
}
