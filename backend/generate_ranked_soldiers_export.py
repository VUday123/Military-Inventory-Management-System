import csv
import random
from pathlib import Path

RANK_DISTRIBUTION = {
    "SUPER ADMINISTRATOR": 1,
    "COMMANDING OFFICER": 3,
    "LOGISTICS OFFICER": 7,
    "WAREHOUSE OFFICER": 15,
    "MAINTENANCE OFFICER": 24,
    "UNIT OFFICER": 40,
    "SOLDIER": 60,
}

RANK_BASE_USERNAME = {
    "SUPER ADMINISTRATOR": "super-admin",
    "COMMANDING OFFICER": "commanding-officer",
    "LOGISTICS OFFICER": "logistics-officer",
    "WAREHOUSE OFFICER": "warehouse-officer",
    "MAINTENANCE OFFICER": "maintenance-officer",
    "UNIT OFFICER": "unit-officer",
    "SOLDIER": "soldier",
}

RANK_BASE_POST = {
    "SUPER ADMINISTRATOR": "HQ Command Center",
    "COMMANDING OFFICER": "Operations Command",
    "LOGISTICS OFFICER": "Supply Corridor",
    "WAREHOUSE OFFICER": "Central Warehouse",
    "MAINTENANCE OFFICER": "Repair Bay",
    "UNIT OFFICER": "Field Unit HQ",
    "SOLDIER": "Forward Outpost",
}

RANK_INVENTORY_POOL = {
    "SUPER ADMINISTRATOR": [
        "Secure console",
        "Encrypted comms",
        "Emergency seal",
        "Command backup battery",
        "Strategic map",
        "Secure briefcase",
        "Priority override key",
    ],
    "COMMANDING OFFICER": [
        "Operations tablet",
        "Field laptop",
        "Portable generator",
        "Satellite beacon",
        "Encrypted headset",
        "Tactical whiteboard",
        "Mission dossier",
    ],
    "LOGISTICS OFFICER": [
        "Cargo pallets",
        "Fuel drums",
        "Portable freezer",
        "Supply manifest",
        "Pallet scanner",
        "Resupply checklist",
        "Logistics tablet",
    ],
    "WAREHOUSE OFFICER": [
        "Warehouse key",
        "Portable scanner",
        "Inventory tags",
        "RFID reader",
        "Forklift pass",
        "Storage map",
        "Shipping manifest",
    ],
    "MAINTENANCE OFFICER": [
        "Toolkit",
        "Drone battery",
        "Diagnostic tablet",
        "Spare rotor",
        "Lubricant kit",
        "Repair manual",
        "Safety goggles",
    ],
    "UNIT OFFICER": [
        "Field notebook",
        "Ration packs",
        "Signal flares",
        "Compass kit",
        "Tactical vest",
        "Binoculars",
        "Patrol roster",
    ],
    "SOLDIER": [
        "Uniform set",
        "Water ration",
        "Toolbox",
        "Night-vision goggles",
        "Ammunition pack",
        "First aid kit",
        "Camouflage paint",
    ],
}

WEAPON_POOL = {
    "SUPER ADMINISTRATOR": ["M9 Pistol x1", "Command carbine x1"],
    "COMMANDING OFFICER": ["M4 Carbine x1", "M9 Pistol x1"],
    "LOGISTICS OFFICER": ["M4 Carbine x1", "M9 Pistol x1"],
    "WAREHOUSE OFFICER": ["M9 Pistol x1", "M4 Carbine x1"],
    "MAINTENANCE OFFICER": ["M4 Carbine x1", "M9 Pistol x1"],
    "UNIT OFFICER": ["M4 Carbine x2", "M9 Pistol x1"],
    "SOLDIER": ["M4 Rifle x1", "M9 Pistol x1"],
}

GRENADE_POOL = {
    "SUPER ADMINISTRATOR": ["M67 Grenade x2", "M18 Smoke Grenade x2"],
    "COMMANDING OFFICER": ["M18 Smoke Grenade x3", "M67 Grenade x2"],
    "LOGISTICS OFFICER": ["M67 Grenade x4", "M18 Smoke Grenade x2"],
    "WAREHOUSE OFFICER": ["M18 Smoke Grenade x2", "M67 Grenade x2"],
    "MAINTENANCE OFFICER": ["Flashbang x2", "M18 Smoke Grenade x1"],
    "UNIT OFFICER": ["M67 Grenade x3", "M18 Smoke Grenade x1"],
    "SOLDIER": ["M67 Grenade x2", "M18 Smoke Grenade x1"],
}

VEST_POOL = {
    "SUPER ADMINISTRATOR": ["Tactical vest x1", "Command vest x1"],
    "COMMANDING OFFICER": ["Command vest x1", "Tactical vest x1"],
    "LOGISTICS OFFICER": ["Load-bearing vest x1", "Protective vest x1"],
    "WAREHOUSE OFFICER": ["Protective vest x1", "Body armor x1"],
    "MAINTENANCE OFFICER": ["Maintenance vest x1", "Body armor x1"],
    "UNIT OFFICER": ["Tactical vest x1", "Body armor x1"],
    "SOLDIER": ["Body armor x1", "Tactical vest x1"],
}

MEDICAL_POOL = {
    "SUPER ADMINISTRATOR": ["Medical kit x1", "Advanced trauma kit x1"],
    "COMMANDING OFFICER": ["Field medical kit x1", "Medical kit x1"],
    "LOGISTICS OFFICER": ["Field medical kit x1", "Trauma kit x1"],
    "WAREHOUSE OFFICER": ["Medical kit x1", "First aid kit x1"],
    "MAINTENANCE OFFICER": ["First aid kit x1", "Trauma kit x1"],
    "UNIT OFFICER": ["Medical kit x1", "Field medical kit x1"],
    "SOLDIER": ["First aid kit x1", "Medical kit x1"],
}

RANDOM = random.Random(24317)

CORE_ACCOUNTS = [
    {
        "username": "super-admin",
        "rank": "SUPER ADMINISTRATOR",
        "post": "HQ Command Center",
        "password": "superadmin123",
        "inventory": [
            "Secure console",
            "Encrypted comms",
            "Emergency seal",
            "Command backup battery",
        ],
    },
    {
        "username": "commanding-officer",
        "rank": "COMMANDING OFFICER",
        "post": "Operations Command",
        "password": "commanding123",
        "inventory": [
            "Operations tablet",
            "Field laptop",
            "Portable generator",
            "Satellite beacon",
        ],
    },
    {
        "username": "logistics-officer",
        "rank": "LOGISTICS OFFICER",
        "post": "Supply Corridor",
        "password": "logistics123",
        "inventory": [
            "Cargo pallets",
            "Fuel drums",
            "Portable freezer",
            "Supply manifest",
        ],
    },
    {
        "username": "warehouse-officer",
        "rank": "WAREHOUSE OFFICER",
        "post": "Central Warehouse",
        "password": "warehouse123",
        "inventory": [
            "Warehouse key",
            "Portable scanner",
            "Inventory tags",
            "RFID reader",
        ],
    },
    {
        "username": "maintenance-officer",
        "rank": "MAINTENANCE OFFICER",
        "post": "Repair Bay",
        "password": "maintenance123",
        "inventory": [
            "Toolkit",
            "Drone battery",
            "Diagnostic tablet",
            "Spare rotor",
        ],
    },
    {
        "username": "unit-officer",
        "rank": "UNIT OFFICER",
        "post": "Field Unit HQ",
        "password": "unit123",
        "inventory": [
            "Field notebook",
            "Ration packs",
            "Signal flares",
            "Compass kit",
        ],
    },
    {
        "username": "soldier",
        "rank": "SOLDIER",
        "post": "Forward Outpost",
        "password": "soldier123",
        "inventory": [
            "Uniform set",
            "Water ration",
            "Toolbox",
            "Night-vision goggles",
        ],
    },
]


def generate_inventory(rank: str, index: int) -> list[str]:
    pool = RANK_INVENTORY_POOL.get(rank, ["Standard issue kit", "Field rations", "Personal effects"])
    weapon_pool = WEAPON_POOL.get(rank, ["M4 Rifle x1"])
    grenade_pool = GRENADE_POOL.get(rank, ["M67 Grenade x2"])
    vest_pool = VEST_POOL.get(rank, ["Body armor x1"])
    medical_pool = MEDICAL_POOL.get(rank, ["Medical kit x1"])
    inventory = [
        weapon_pool[RANDOM.randrange(len(weapon_pool))],
        grenade_pool[RANDOM.randrange(len(grenade_pool))],
        vest_pool[RANDOM.randrange(len(vest_pool))],
        medical_pool[RANDOM.randrange(len(medical_pool))],
    ]
    item_count = min(3, len(pool))
    for i in range(item_count):
        position = (RANDOM.randrange(len(pool)) + index + i) % len(pool)
        item = pool[position]
        if item not in inventory:
            inventory.append(item)
    return inventory


def build_accounts() -> list[dict[str, str | list[str]]]:
    accounts = list(CORE_ACCOUNTS)
    for rank, required_count in RANK_DISTRIBUTION.items():
        existing_count = sum(1 for account in accounts if account["rank"] == rank)
        for index in range(existing_count + 1, required_count + 1):
            username = f"{RANK_BASE_USERNAME[rank]}-{index}"
            accounts.append(
                {
                    "username": username,
                    "rank": rank,
                    "post": f"{RANK_BASE_POST[rank]} #{index}",
                    "password": f"{username}123",
                    "inventory": generate_inventory(rank, index),
                }
            )

    while len(accounts) < 150:
        soldier_count = sum(1 for account in accounts if account["rank"] == "SOLDIER")
        username = f"soldier-{soldier_count + 1}"
        accounts.append(
            {
                "username": username,
                "rank": "SOLDIER",
                "post": f"Forward Outpost #{soldier_count + 1}",
                "password": f"{username}123",
                "inventory": generate_inventory("SOLDIER", soldier_count + 1),
            }
        )

    return accounts


def write_csv(accounts: list[dict[str, str | list[str]]], output_path: Path) -> None:
    output_path.parent.mkdir(parents=True, exist_ok=True)
    with output_path.open("w", newline="", encoding="utf-8") as csv_file:
        writer = csv.writer(csv_file)
        writer.writerow(["username", "password", "rank", "post", "inventory"])
        for account in accounts:
            writer.writerow([
                account["username"],
                account["password"],
                account["rank"],
                account["post"],
                "|".join(account["inventory"]),
            ])


if __name__ == "__main__":
    accounts = build_accounts()
    output_path = Path("backend/ranked-soldiers-export.csv")
    write_csv(accounts, output_path)
    print(f"wrote {output_path.resolve()}")
