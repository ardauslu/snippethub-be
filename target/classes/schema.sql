-- Spring Modulith'in kendi olusturdugu event_publication tablosu, serialized_event
-- kolonunu varsayilan olarak varchar(255) yapiyor. Kucuk bir snippet'in JSON'a
-- serilestirilmis event'i bile bunu kolayca asiyor. Hibernate tabloyu
-- olusturduktan SONRA (defer-datasource-initialization: true sayesinde) bu script
-- calisip kolonu TEXT'e genisletiyor.
ALTER TABLE IF EXISTS event_publication ALTER COLUMN serialized_event TYPE TEXT;
