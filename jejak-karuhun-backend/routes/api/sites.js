const express = require('express');
const router = express.Router();
const siteController = require('../../controllers/siteController');

// GET /api/sites/explore - Mendapatkan situs untuk peta
router.get('/explore', siteController.getExploreSites);

// GET /api/sites/:id - Mendapatkan detail situs spesifik
router.get('/:id', siteController.getSiteById);

// GET /api/sites/ - Mendapatkan semua situs (Letakkan di bawah agar tidak konflik dengan /explore)
router.get('/', siteController.getAllSites);

module.exports = router;
