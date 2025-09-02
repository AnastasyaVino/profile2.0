ALTER TABLE public.contact_person
ADD COLUMN id_company BIGINT REFERENCES public.company(id_company);