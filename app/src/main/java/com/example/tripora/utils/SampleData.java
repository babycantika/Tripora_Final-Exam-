package com.example.tripora.utils;

import com.example.tripora.models.TravelPackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class SampleData {

    public static List<TravelPackage> getSamplePackages() {
        List<TravelPackage> list = new ArrayList<>();

        list.add(new TravelPackage(
                "pkg_1",
                "Bali Paradise Escape",
                "Bali",
                "Indonesia",
                "Experience the ultimate tropical serenity with private luxury villa stay, sunset dinners at Seminyak, and guided temple tours in Ubud.",
                1250.00,
                "5 Days / 4 Nights",
                "Beach & Culture",
                "https://images.unsplash.com/photo-1537996194471-e657df975ab4?auto=format&fit=crop&w=1200&q=80",
                4.9f,
                true,
                Arrays.asList("Private Villa", "Airport Transfer", "Daily Spa", "Guided Tours", "Breakfast Included"),
                Arrays.asList(
                        "Day 1: Arrival in Bali, check-in to luxury villa, sunset dinner at Seminyak.",
                        "Day 2: Ubud cultural tour, Tegalalang Rice Terrace, Sacred Monkey Forest.",
                        "Day 3: Uluwatu Temple sunset and Kecak dance performance.",
                        "Day 4: Full day relaxation, traditional Balinese spa and wellness treatment.",
                        "Day 5: Souvenir shopping and departure transfer."
                )
        ));

        list.add(new TravelPackage(
                "pkg_2",
                "Raja Ampat Discovery",
                "Raja Ampat",
                "Indonesia",
                "Dive into the world's richest marine biodiversity. Crystal clear turquoise waters, limestone karst islands, and pristine coral reefs.",
                2450.00,
                "7 Days / 6 Nights",
                "Adventure & Diving",
                "https://images.unsplash.com/photo-1516690561799-46d8f74f9abf?auto=format&fit=crop&w=1200&q=80",
                5.0f,
                true,
                Arrays.asList("Eco Resort", "Scuba Diving Gear", "Boat Transfers", "All Meals", "Marine Biologist Guide"),
                Arrays.asList(
                        "Day 1: Arrival in Sorong, speedboat transfer to eco-resort in Raja Ampat.",
                        "Day 2: Guided snorkeling and diving at Manta Sandy.",
                        "Day 3: Island hopping at Wayag viewpoints and crystal lagoon.",
                        "Day 4: Underwater photography masterclass and night dive.",
                        "Day 5: Visit local Papayan village and cultural exchange.",
                        "Day 6: Relaxation and sunset beach barbecue.",
                        "Day 7: Return speedboat to Sorong and departure flight."
                )
        ));

        list.add(new TravelPackage(
                "pkg_3",
                "Labuan Bajo Adventure",
                "Labuan Bajo",
                "Indonesia",
                "Sail across majestic Flores seas aboard a traditional Phinisi yacht, meet the legendary Komodo dragons, and pink sand beaches.",
                1890.00,
                "4 Days / 3 Nights",
                "Cruise & Wildlife",
                "https://images.unsplash.com/photo-1578593147286-131804d088f1?auto=format&fit=crop&w=1200&q=80",
                4.8f,
                true,
                Arrays.asList("Luxury Phinisi Yacht", "Private Cabin", "Snorkeling Equipment", "Professional Chef", "Park Ranger Guide"),
                Arrays.asList(
                        "Day 1: Embarkation at Labuan Bajo harbor, sail to Kelor Island for hiking and snorkeling.",
                        "Day 2: Komodo National Park trek to see Komodo dragons, afternoon at Pink Beach.",
                        "Day 3: Sunrise hike at Padar Island, manta ray spotting at Manta Point.",
                        "Day 4: Morning swim at Kanawa Island and return to Labuan Bajo for departure."
                )
        ));

        list.add(new TravelPackage(
                "pkg_4",
                "Kyoto Cultural Journey",
                "Kyoto",
                "Japan",
                "Immerse yourself in historic Japan with serene bamboo forests, ancient temples, traditional tea ceremonies, and luxury ryokan stays.",
                2150.00,
                "6 Days / 5 Nights",
                "Culture & Heritage",
                "https://images.unsplash.com/photo-1493976040374-85c8e12f0c0e?auto=format&fit=crop&w=1200&q=80",
                4.9f,
                true,
                Arrays.asList("Traditional Ryokan", "Kaiseki Dinners", "Tea Ceremony", "Private Guide", "JR Rail Pass"),
                Arrays.asList(
                        "Day 1: Arrival in Kyoto, check-in to historic ryokan with hot spring bath (onsen).",
                        "Day 2: Fushimi Inari shrine torii gates and Kiyomizu-dera temple tour.",
                        "Day 3: Arashiyama bamboo grove and traditional tea ceremony experience.",
                        "Day 4: Gion district Geisha district walking tour and fine dining.",
                        "Day 5: Golden Pavilion (Kinkaku-ji) and zen rock gardens.",
                        "Day 6: Morning meditation session and departure."
                )
        ));

        list.add(new TravelPackage(
                "pkg_5",
                "Swiss Alps Experience",
                "Interlaken & Zermatt",
                "Switzerland",
                "Breathtaking snow-capped peaks, luxury alpine chalets, world-class scenic train rides, and pristine mountain air.",
                3200.00,
                "7 Days / 6 Nights",
                "Mountain & Luxury",
                "https://images.unsplash.com/photo-1530122037265-a5f1f91d3b99?auto=format&fit=crop&w=1200&q=80",
                4.9f,
                true,
                Arrays.asList("Alpine Chalet", "Glacier Express Ticket", "Cable Car Passes", "Spa Access", "Swiss Breakfast"),
                Arrays.asList(
                        "Day 1: Arrival in Zurich, scenic train transfer to Interlaken luxury hotel.",
                        "Day 2: Jungfraujoch 'Top of Europe' excursion and ice palace visit.",
                        "Day 3: Lake Thun boat cruise and medieval castle tour.",
                        "Day 4: Travel to Zermatt, majestic views of the iconic Matterhorn.",
                        "Day 5: Gornergrat railway journey and alpine hiking.",
                        "Day 6: Luxury spa day and fondue dinner.",
                        "Day 7: Return journey to Zurich and departure."
                )
        ));

        list.add(new TravelPackage(
                "pkg_6",
                "Maldives Luxury Retreat",
                "Baa Atoll",
                "Maldives",
                "Overwater luxury bungalow with private infinity pool, direct lagoon access, and world-class underwater dining.",
                3800.00,
                "5 Days / 4 Nights",
                "Island & Luxury",
                "https://images.unsplash.com/photo-1514282401047-d79a71a590e8?auto=format&fit=crop&w=1200&q=80",
                5.0f,
                true,
                Arrays.asList("Overwater Villa", "Seaplane Transfer", "Underwater Restaurant", "Butler Service", "Sunset Cruise"),
                Arrays.asList(
                        "Day 1: Seaplane arrival at resort island, check-in to overwater villa.",
                        "Day 2: Dolphin cruise at sunset and couple's spa treatment.",
                        "Day 3: Snorkeling house reef and private sandbank picnic.",
                        "Day 4: Fine dining at underwater restaurant 5.8.",
                        "Day 5: Leisure breakfast and seaplane transfer to Male."
                )
        ));

        list.add(new TravelPackage(
                "pkg_7",
                "Paris Romantic Escape",
                "Paris",
                "France",
                "Experience the City of Light with private Eiffel Tower access, Seine River dinner cruise, and boutique luxury hotel accommodations.",
                1950.00,
                "5 Days / 4 Nights",
                "City & Romance",
                "https://images.unsplash.com/photo-1502602898657-3e91760cbb34?auto=format&fit=crop&w=1200&q=80",
                4.7f,
                true,
                Arrays.asList("Boutique Hotel", "Eiffel Tower Skip-the-Line", "Seine Dinner Cruise", "Louvre Private Tour", "Champagne Welcome"),
                Arrays.asList(
                        "Day 1: Arrival in Paris, boutique hotel check-in, evening walk along Champs-Élysées.",
                        "Day 2: Louvre Museum guided tour and Montmartre art stroll.",
                        "Day 3: Eiffel Tower summit access and romantic Seine dinner cruise.",
                        "Day 4: Palace of Versailles day trip and royal gardens.",
                        "Day 5: Parisian café breakfast and departure."
                )
        ));

        list.add(new TravelPackage(
                "pkg_8",
                "Singapore City Explorer",
                "Singapore",
                "Singapore",
                "Modern architectural marvels, lush botanical gardens, world-renowned hawker gastronomy, and five-star Marina Bay luxury.",
                1450.00,
                "4 Days / 3 Nights",
                "City & Modern",
                "https://images.unsplash.com/photo-1525625293386-3f8f99389edd?auto=format&fit=crop&w=1200&q=80",
                4.8f,
                true,
                Arrays.asList("Marina Bay Hotel", "Infinity Pool Access", "Gardens by the Bay Tickets", "Food Tour", "Private Transfers"),
                Arrays.asList(
                        "Day 1: Arrival in Singapore, Marina Bay Sands check-in, rooftop infinity pool.",
                        "Day 2: Gardens by the Bay, Supertree Grove, and Flower Dome.",
                        "Day 3: Chinatown and Little India cultural walk, Michelin-starred hawker tour.",
                        "Day 4: Orchard Road shopping and departure."
                )
        ));

        return list;
    }
}
