package com.emppf;

import com.emppf.dao.*;
import com.emppf.model.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UsersRepository usersRepository;
    private final EntreprisesRepository entreprisesRepository;
    private final PlanAnnuelPassationRepository papRepository;
    private final MarketsRepository marketsRepository;
    private final ContractsRepository contractsRepository;
    private final DossiersRepository dossiersRepository;
    private final TransactionsRepository transactionsRepository;
    private final RapportExecutionRepository rapportExecutionRepository;

    public DataInitializer(UsersRepository usersRepository, 
                           EntreprisesRepository entreprisesRepository,
                           PlanAnnuelPassationRepository papRepository,
                           MarketsRepository marketsRepository,
                           ContractsRepository contractsRepository,
                           DossiersRepository dossiersRepository,
                           TransactionsRepository transactionsRepository,
                           RapportExecutionRepository rapportExecutionRepository) {
        this.usersRepository = usersRepository;
        this.entreprisesRepository = entreprisesRepository;
        this.papRepository = papRepository;
        this.marketsRepository = marketsRepository;
        this.contractsRepository = contractsRepository;
        this.dossiersRepository = dossiersRepository;
        this.transactionsRepository = transactionsRepository;
        this.rapportExecutionRepository = rapportExecutionRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (usersRepository.count() > 0) return;

        // 1. Create Users
        Users prm = new Users();
        prm.setFirstName("Jean");
        prm.setLastName("PRM");
        prm.setEmail("prm@example.com");
        prm.setPassword("password");
        prm.setRole(RoleUsers.PRM);
        prm.setDateCreation(LocalDate.now());
        usersRepository.save(prm);

        Users daf = new Users();
        daf.setFirstName("Marie");
        daf.setLastName("DAF");
        daf.setEmail("daf@example.com");
        daf.setPassword("password");
        daf.setRole(RoleUsers.DAF);
        daf.setDateCreation(LocalDate.now());
        usersRepository.save(daf);
        
        for (int i = 1; i <= 20; i++) {
            Users user = new Users();
            user.setFirstName("User" + i);
            user.setLastName("LastName" + i);
            user.setEmail("user" + i + "@example.com");
            user.setPassword("password");
            user.setRole(RoleUsers.ADMIN);
            user.setDateCreation(LocalDate.now());
            usersRepository.save(user);
        }

        // 2. Create Entreprises
        List<Entreprises> entreprises = new ArrayList<>();
        for (int i = 1; i <= 25; i++) {
            Entreprises e = new Entreprises();
            e.setNom("Entreprise " + i);
            e.setAdresse("Adresse " + i);
            e.setTelephone("01234567" + i);
            e.setEmail("contact@entreprise" + i + ".com");
            e.setRepresentant("Représentant " + i);
            e.setRaisonSociale("Société Anonyme");
            e.setStatusJuridique("Privé");
            e.setNumeroRegistre("RCCM-" + i);
            e.setNif("NIF-" + i);
            e.setStatut(i % 2 == 0 ? StatutEntreprises.TITULAIRE : StatutEntreprises.SOUMISSIONNAIRE);
            entreprises.add(entreprisesRepository.save(e));
        }

        // 3. Create PlanAnnuelPassation
        List<PlanAnnuelPassation> paps = new ArrayList<>();
        for (int i = 0; i < 21; i++) {
            PlanAnnuelPassation pap = new PlanAnnuelPassation();
            pap.setAnnee(2024 - i);
            pap.setDateCreation(LocalDate.now().minusYears(i));
            pap.setReferenceBudgetaire("REF-" + (2024 - i) + "-001");
            pap.setValide(true);
            pap.setPrm(prm);
            pap.setDaf(daf);
            paps.add(papRepository.save(pap));
        }

        // 4. Create Markets
        Random random = new Random();
        List<Markets> markets = new ArrayList<>();
        for (int i = 1; i <= 30; i++) {
            Markets m = new Markets();
            m.setNumeroMarket("MKT-2024-" + String.format("%03d", i));
            m.setIntitule("Marché de " + (i % 2 == 0 ? "Construction " : "Fourniture ") + i);
            m.setObjet("Objet du marché " + i);
            m.setMontant(1000000.0 + random.nextInt(10000000));
            m.setDelaiExecution(6 + random.nextInt(18));
            m.setFinancement("Budget National");
            m.setDateLancement(LocalDate.now().minusMonths(6));
            m.setLieuLivraisonTravaux("Lieu " + i);
            m.setStatus(StatusMarket.values()[random.nextInt(StatusMarket.values().length)]);
            m.setTypeMarket(TypeMarket.values()[random.nextInt(TypeMarket.values().length)]);
            m.setPlanAnnuelPassation(paps.get(0));
            markets.add(marketsRepository.save(m));
        }

        // 5. Create Contracts
        for (int i = 0; i < 25; i++) {
            Markets m = markets.get(i);
            Contracts c = new Contracts();
            c.setNumeroContract("CONTR-" + m.getNumeroMarket());
            c.setDateSignedOn(LocalDate.now().minusMonths(4));
            c.setDateExpiresOn(LocalDate.now().plusMonths(m.getDelaiExecution()));
            c.setStatusContrat(StatusContrat.SIGNE);
            c.setStatutExecution(StatutExecution.EN_COURS);
            c.setDescription("Contrat pour le marché " + m.getNumeroMarket());
            c.setBudget(m.getMontant());
            c.setMarkets(m);
            contractsRepository.save(c);
        }

        // 6. Create Dossiers
        for (int i = 1; i <= 30; i++) {
            Dossiers d = new Dossiers();
            d.setIntitule("Dossier Technique " + i);
            d.setNomFichier("document_" + i + ".pdf");
            d.setTypeFichier("PDF");
            d.setUrl("https://example.com/files/doc" + i + ".pdf");
            d.setDateUpload(LocalDate.now().minusDays(i));
            d.setMarkets(markets.get(random.nextInt(markets.size())));
            d.setEntreprises(entreprises.get(random.nextInt(entreprises.size())));
            dossiersRepository.save(d);
        }

        // 7. Create Transactions
        List<Contracts> savedContracts = contractsRepository.findAll();
        for (int i = 1; i <= 30; i++) {
            Transactions t = new Transactions();
            t.setMontantTransaction(500000.0 + random.nextInt(2000000));
            t.setDateTransaction(LocalDate.now().minusDays(i));
            t.setDescription("Paiement partiel " + i);
            t.setType(TypeTransaction.values()[random.nextInt(TypeTransaction.values().length)]);
            t.setContracts(savedContracts.get(random.nextInt(savedContracts.size())));
            transactionsRepository.save(t);
        }

        // 8. Create Rapports d'Exécution
        for (int i = 1; i <= 30; i++) {
            RapportExecution re = new RapportExecution();
            re.setTitre("Rapport Mensuel " + i);
            re.setEtatAvancement(random.nextInt(101));
            re.setActivitesRealisees("Activités réalisées pour la période " + i);
            re.setDifficultesRencontrees("Difficultés rencontrées " + i);
            re.setPerspectives("Perspectives pour le mois suivant " + i);
            re.setDateRapport(LocalDate.now().minusDays(i * 2));
            re.setContract(savedContracts.get(random.nextInt(savedContracts.size())));
            rapportExecutionRepository.save(re);
        }
    }
}
