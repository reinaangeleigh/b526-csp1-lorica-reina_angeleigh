-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 29, 2026 at 03:41 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `studio_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `albums`
--

CREATE TABLE `albums` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `year` int(11) NOT NULL,
  `artist_id` int(11) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `albums`
--

INSERT INTO `albums` (`id`, `name`, `year`, `artist_id`, `is_archived`) VALUES
(1, 'The Tortured Poets Department', 2024, 1, 0),
(2, 'Midnights', 2022, 1, 0),
(3, 'SOUR', 2021, 2, 0),
(4, 'GUTS', 2023, 2, 0),
(5, 'Emails I Can’t Send', 2022, 3, 0),
(6, 'Short n Sweet', 2024, 3, 0),
(7, 'HIT ME HARD AND SOFT', 2024, 4, 0),
(8, 'Happier Than Ever', 2021, 4, 0),
(9, 'Yours Truly', 2013, 5, 0),
(10, 'My Everything', 2014, 5, 0);

-- --------------------------------------------------------

--
-- Table structure for table `artists`
--

CREATE TABLE `artists` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `artists`
--

INSERT INTO `artists` (`id`, `name`, `is_archived`) VALUES
(1, 'Taylor Swift', 0),
(2, 'Olivia Rodrigo', 0),
(3, 'Sabrina Carpenter', 0),
(4, 'Billie Eilish', 0),
(5, 'Ariana Grande', 0);

-- --------------------------------------------------------

--
-- Table structure for table `playlists`
--

CREATE TABLE `playlists` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `date_created` timestamp NOT NULL DEFAULT current_timestamp(),
  `user_id` int(11) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `playlists`
--

INSERT INTO `playlists` (`id`, `name`, `date_created`, `user_id`, `is_archived`) VALUES
(1, 'Heartbreak Era', '2026-12-20 22:24:25', 1, 0),
(2, 'Main Character Energy', '2026-12-20 22:24:25', 2, 0),
(3, 'Late Night Vibes', '2026-12-20 22:24:25', 3, 0),
(4, 'Toxic Love', '2026-12-20 22:24:25', 4, 0),
(5, 'Feel Good Hits', '2026-12-20 22:24:25', 5, 0);

-- --------------------------------------------------------

--
-- Table structure for table `playlist_songs`
--

CREATE TABLE `playlist_songs` (
  `id` int(11) NOT NULL,
  `playlist_id` int(11) NOT NULL,
  `song_id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `playlist_songs`
--

INSERT INTO `playlist_songs` (`id`, `playlist_id`, `song_id`) VALUES
(1, 1, 5),
(2, 1, 7),
(3, 1, 15),
(4, 1, 1),
(5, 2, 4),
(6, 2, 11),
(7, 2, 16),
(8, 2, 19),
(9, 3, 2),
(10, 3, 17),
(11, 3, 13),
(12, 3, 18),
(13, 4, 6),
(14, 4, 8),
(15, 4, 10),
(16, 4, 12),
(17, 5, 3),
(18, 5, 9),
(19, 5, 14),
(20, 5, 20);

-- --------------------------------------------------------

--
-- Table structure for table `songs`
--

CREATE TABLE `songs` (
  `id` int(11) NOT NULL,
  `title` varchar(150) NOT NULL,
  `genre` varchar(50) NOT NULL,
  `length` varchar(10) NOT NULL,
  `album_id` int(11) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `songs`
--

INSERT INTO `songs` (`id`, `title`, `genre`, `length`, `album_id`, `is_archived`) VALUES
(1, 'Fortnight', 'Pop', '3:48', 1, 0),
(2, 'Down Bad', 'Pop', '4:21', 1, 0),
(3, 'Anti-Hero', 'Pop', '3:20', 2, 0),
(4, 'Bejeweled', 'Pop', '3:14', 2, 0),
(5, 'drivers license', 'Pop', '4:02', 3, 0),
(6, 'good 4 u', 'Pop Rock', '2:58', 3, 0),
(7, 'vampire', 'Pop Rock', '3:39', 4, 0),
(8, 'bad idea right?', 'Pop Rock', '3:04', 4, 0),
(9, 'Nonsense', 'Pop', '2:43', 5, 0),
(10, 'because i liked a boy', 'Pop', '3:16', 5, 0),
(11, 'Espresso', 'Pop', '2:55', 6, 0),
(12, 'Please Please Please', 'Pop', '3:06', 6, 0),
(13, 'LUNCH', 'Pop', '2:59', 7, 0),
(14, 'BIRDS OF A FEATHER', 'Pop', '3:30', 7, 0),
(15, 'Happier Than Ever', 'Pop Rock', '4:58', 8, 0),
(16, 'Therefore I Am', 'Pop', '2:54', 8, 0),
(17, 'The Way', 'R&B', '3:47', 9, 0),
(18, 'Baby I', 'R&B', '3:17', 9, 0),
(19, 'Problem', 'Pop', '3:14', 10, 0),
(20, 'Break Free', 'EDM', '3:34', 10, 0);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(100) NOT NULL,
  `role` varchar(10) NOT NULL DEFAULT 'USER',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `is_archived` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `email`, `role`, `created_at`, `is_archived`) VALUES
(1, 'reinalorica', '$2a$10$5q1IvnvyzW2J1o.2v86fWedjpOQuQOfcGe7sSUG6j1S586yUwdrD6', 'reina.lorica@gmail.com', 'ADMIN', '2026-12-20 22:23:29', 0),
(2, 'angeleighaguilar', '$2a$10$XEzl0V95sc3vGDKqoDNj3OfMO1NKwnYkmT92YilmT2N6H96mP.Joq', 'angeleigh.aguilar@gmail.com', 'USER', '2026-12-20 22:23:29', 0),
(3, 'keithleendizon', '$2a$10$7W9cQwdcQ34umRzuNXOZgeLEIvJcoWBTUTddHRgrnCgp9AbEpgt5.', 'keithleen.dizon@gmail.com', 'USER', '2026-12-20 22:23:29', 0),
(4, 'racheldelacruz', '$2a$10$tiUioji3z4bU9sTsAkOLvep4n8AvgFJpyGINOjNHXSx74QHIDWkAO', 'rachel.delacruz@gmail.com', 'USER', '2026-12-20 22:23:29', 0),
(5, 'jarethronquillo', '$2a$10$JWZQp/ngOwpNx9TL7O8Bnep1WiCPWQooJYkJyOvnISfGZ3KvbEcTy', 'jareth.ronquillo@gmail.com', 'USER', '2026-12-20 22:23:29', 0),
(6, 'angel1234', '$2a$10$f8PmU9MAiGTDvH1zeLILEuS5KKf6l7kn0kTDhaJk9HOyEYFMcfI3W', 'angel1234@gmail.com', 'USER', '2026-12-29 00:00:00', 0);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `albums`
--
ALTER TABLE `albums`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_albums_artist_id` (`artist_id`);

--
-- Indexes for table `artists`
--
ALTER TABLE `artists`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `playlists`
--
ALTER TABLE `playlists`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uq_playlists_user_id` (`user_id`);

--
-- Indexes for table `playlist_songs`
--
ALTER TABLE `playlist_songs`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_playlist_songs_playlist_id` (`playlist_id`),
  ADD KEY `fk_playlist_songs_song_id` (`song_id`);

--
-- Indexes for table `songs`
--
ALTER TABLE `songs`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_songs_album_id` (`album_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `albums`
--
ALTER TABLE `albums`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `artists`
--
ALTER TABLE `artists`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `playlists`
--
ALTER TABLE `playlists`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `playlist_songs`
--
ALTER TABLE `playlist_songs`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT for table `songs`
--
ALTER TABLE `songs`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `albums`
--
ALTER TABLE `albums`
  ADD CONSTRAINT `fk_albums_artist_id` FOREIGN KEY (`artist_id`) REFERENCES `artists` (`id`) ON UPDATE CASCADE;

--
-- Constraints for table `playlists`
--
ALTER TABLE `playlists`
  ADD CONSTRAINT `fk_playlists_user_id` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `playlist_songs`
--
ALTER TABLE `playlist_songs`
  ADD CONSTRAINT `fk_playlist_songs_playlist_id` FOREIGN KEY (`playlist_id`) REFERENCES `playlists` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_playlist_songs_song_id` FOREIGN KEY (`song_id`) REFERENCES `songs` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `songs`
--
ALTER TABLE `songs`
  ADD CONSTRAINT `fk_songs_album_id` FOREIGN KEY (`album_id`) REFERENCES `albums` (`id`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
