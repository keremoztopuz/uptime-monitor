# uptime-monitor

URL'leri düzenli kontrol edip durumunu kaydeden, küçük bir uptime izleme servisi.
Amaç: Java + Linux + Docker + DevOps becerilerini tek projede, uygulayarak öğrenmek.

Deadline: **6 Kasım 2026 (Cuma)**. Askerlik öncesi proje canlıda ve GitHub'da olacak.

## 10 günlük plan

| Gün | İş | Çıktı |
|---|---|---|
| Çar 28 Eki | Maven projesi, URL kontrol eden Java CLI. VPS al, SSH key ile gir | CLI çalışıyor, sunucuya giriş var |
| Per 29 | CLI'ı sunucuya taşı, `cron` + `systemd` servisi, `grep`/`journalctl` ile log oku | Reboot sonrası servis kendiliğinden kalkıyor |
| Cum 30 | Spring Boot'a geç, site ekle/sil/listele REST API | API çalışıyor |
| Cmt 31 | PostgreSQL + JPA, kontrol geçmişi, `@Scheduled` | Veri kalıcı, kontrol otomatik |
| Paz 1 Kas | JUnit testleri, multi-stage Dockerfile | Image build oluyor |
| Pzt 2 | `docker-compose` (app + db), healthcheck, volume | Tek komutla ayağa kalkıyor |
| Sal 3 | GitHub Actions: build + test + image'ı GHCR'a push | Her push'ta pipeline çalışıyor |
| Çar 4 | VPS'e deploy, nginx reverse proxy, `ufw` | İnternetten erişilebilir |
| Per 5 | HTTPS (domain varsa), key-only SSH, `fail2ban`, kasıtlı bozma denemeleri | Sertleştirilmiş sunucu |
| Cum 6 | Tampon, README, notlar, "dönünce yapılacaklar" | Proje GitHub'da |

## Yetişmezse sırayla kes

1. HTTPS
2. GitHub Actions
3. Testler

Kesilmeyecekler: Java CLI/API, Linux servis, Docker, VPS'e deploy, README.

## Askerden sonra

- Prometheus + Grafana ile izleme
- Terraform + Ansible
- Kubernetes (k3s/kind)
- Ev sunucusu kurulumu (Cloudflare Tunnel ile)

## Notlar (neyi bozdum, nasıl çözdüm)

_Her gün buraya 5 satır ekle._
