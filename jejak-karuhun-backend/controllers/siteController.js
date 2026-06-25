const axios = require('axios');

// Default location: Kuningan, Jawa Barat
const DEFAULT_LAT = -6.9750;
const DEFAULT_LON = 108.4833;
const RADIUS = 100000; // 100km (Lebih luas, mencakup Cirebon, Majalengka, dll)

// Helper function to get API Key
const getApiKey = () => {
    return process.env.OTM_API_KEY;
};

// Mendapatkan situs berdasarkan radius (Kuningan, Jawa Barat)
const getAllSites = async (req, res) => {
    try {
        const apiKey = getApiKey();
        if (!apiKey || apiKey === 'your_opentripmap_api_key_here') {
            return res.status(500).json({ success: false, message: "API Key OpenTripMap belum diatur di file .env", data: [] });
        }

        const url = `https://api.opentripmap.com/0.1/en/places/radius?radius=${RADIUS}&lon=${DEFAULT_LON}&lat=${DEFAULT_LAT}&kinds=historic,cultural&apikey=${apiKey}`;
        const response = await axios.get(url);

        // Mapping raw OTM Feature data to our app's HeritageSite format
        const sites = response.data.features.map(feature => {
            const props = feature.properties;
            const geo = feature.geometry.coordinates; // [lon, lat]

            return {
                id: props.xid,
                title: props.name || "Situs Tanpa Nama",
                description: "Klik untuk melihat detail lengkap...", // Radius API tidak memberi teks wiki
                location: "Kuningan, Jawa Barat",
                category: props.kinds.includes('historic') ? "Situs Bersejarah" : "Kebudayaan",
                tag: props.kinds.includes('historic') ? "SEJARAH" : "BUDAYA",
                imageUrl: "https://images.unsplash.com/photo-1596404987012-68fb462f4e04", // Placeholder image
                latitude: geo[1],
                longitude: geo[0]
            };
        }).filter(site => site.title !== "Situs Tanpa Nama"); // Buang data yang tidak ada namanya

        res.json({
            success: true,
            message: "Berhasil mengambil data dari OpenTripMap (Radius Kuningan)",
            data: sites
        });
    } catch (error) {
        console.error(error);
        res.status(500).json({ success: false, message: "Gagal mengambil data dari OpenTripMap", data: null });
    }
};

// Untuk explore map, kita gunakan data yang sama dengan radius
const getExploreSites = getAllSites;

// Mendapatkan detail spesifik situs berdasarkan XID OpenTripMap
const getSiteById = async (req, res) => {
    try {
        const apiKey = getApiKey();
        const { id } = req.params;

        const url = `https://api.opentripmap.com/0.1/en/places/xid/${id}?apikey=${apiKey}`;
        const response = await axios.get(url);
        const data = response.data;

        const siteDetail = {
            id: data.xid,
            title: data.name || "Situs Tanpa Nama",
            description: data.wikipedia_extracts?.text || "Maaf, deskripsi sejarah untuk situs ini belum tersedia di Wikipedia.",
            location: data.address?.city ? `${data.address.city}, ${data.address.state || 'Jawa Barat'}` : "Kuningan, Jawa Barat",
            category: "Situs Bersejarah",
            tag: "SEJARAH",
            imageUrl: data.image || "https://images.unsplash.com/photo-1596404987012-68fb462f4e04",
            latitude: data.point.lat,
            longitude: data.point.lon
        };

        res.json({
            success: true,
            message: "Berhasil mengambil detail situs",
            data: siteDetail
        });
    } catch (error) {
        console.error(error);
        res.status(404).json({ success: false, message: "Situs tidak ditemukan atau terjadi kesalahan server", data: null });
    }
};

module.exports = {
    getAllSites,
    getExploreSites,
    getSiteById
};
