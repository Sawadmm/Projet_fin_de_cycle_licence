package com.emppf;

import com.emppf.dao.*;
import com.emppf.model.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;

@SpringBootApplication
public class BackendServicesApplication implements CommandLineRunner {

    private final UsersRepository usersRepository;
    private final MarketsRepository marketsRepository;
    private final EntreprisesRepository entreprisesRepository;
    private final DossiersRepository dossiersRepository;
    private final ContractsRepository contractsRepository;
    private final GarantieBonneExecutionRepository garantieBonneExecutionRepository;
    private final CandidatureRepository candidatureRepository;
    private final CompteRenduRepository compteRenduRepository;
    private final OrdreDeServiceRepository ordreDeServiceRepository;
    private final PenaliteRepository penaliteRepository;
    private final ExecutionRepository executionRepository;
    private final  NotificationsRepository notificationsRepository;

    public BackendServicesApplication(UsersRepository usersRepository,
                                      MarketsRepository marketsRepository,
                                      EntreprisesRepository entreprisesRepository,
                                      DossiersRepository dossiersRepository,
                                      ContractsRepository contractsRepository,
                                      CandidatureRepository candidatureRepository,
                                      CompteRenduRepository compteRenduRepository,
                                      ExecutionRepository executionRepository,
                                      GarantieBonneExecutionRepository garantieBonneExecutionRepository,
                                      OrdreDeServiceRepository ordreDeServiceRepository,
                                      PenaliteRepository penaliteRepository,
                                      NotificationsRepository notificationsRepository
                                      )
    {
        this.usersRepository = usersRepository;
        this.marketsRepository = marketsRepository;
        this.entreprisesRepository = entreprisesRepository;
        this.dossiersRepository = dossiersRepository;
        this.contractsRepository= contractsRepository;
        this.candidatureRepository=candidatureRepository;
        this.compteRenduRepository=compteRenduRepository;
        this.garantieBonneExecutionRepository=garantieBonneExecutionRepository;
        this.ordreDeServiceRepository=ordreDeServiceRepository;
        this.penaliteRepository=penaliteRepository;
        this.executionRepository=executionRepository;
        this. notificationsRepository=notificationsRepository;

    }

    public static void main(String[] args) {
        SpringApplication.run(BackendServicesApplication.class, args);
    }

    @Override
    public void run(String... args) {
        if (usersRepository.count() > 0) return;
        Users user = new Users();
        user.setFirstName("John");
        user.setLastName("Doe");
        user.setEmail("john.doe@example.com");
        usersRepository.save(user);

        Markets market1 = new Markets();
        market1.setNumeroMarket("N306");
        market1.setMontant(5_456_656.0);
        marketsRepository.save(market1);

        Markets market2 = new Markets();
        market2.setNumeroMarket("N30633");
        market2.setMontant(5_436_656.0);
        marketsRepository.save(market2);



        Entreprises entreprise1 = new Entreprises();
        entreprise1.setNom("CIM");
        entreprise1.setEmail("contact@cim.bf");
        entreprise1.setAdresse("Ouagadougou");
        entreprise1.setTelephone("1234567890");
        entreprise1.setRaisonSociale("BTP");
        entreprise1.setRepresentant("John");
        entreprise1.setStatusJuridique("SARL");
        entreprisesRepository.save(entreprise1);

        Entreprises entreprise2 = new Entreprises();
        entreprise2.setNom("TAM");
        entreprise2.setEmail("contact@tam.bf");
        entreprise2.setAdresse("Bobo-Dioulasso");
        entreprise2.setTelephone("0987654321");
        entreprise2.setRaisonSociale("Commerce");
        entreprise2.setRepresentant("Jean");
        entreprise2.setStatusJuridique("SARL");
        entreprisesRepository.save(entreprise2);

        Dossiers dossier1 = new Dossiers();
        dossier1.setIntitule("Dossier 1");
        dossier1.setDateUpload(LocalDate.now());
        dossier1.setEntreprises(entreprise1);
        dossier1.setMarkets(market1);
        dossiersRepository.save(dossier1);

        Dossiers dossier2 = new Dossiers();
        dossier2.setIntitule("Dossier 2");
        dossier2.setDateUpload(LocalDate.now());
        dossier2.setEntreprises(entreprise2);
        dossier2.setMarkets(market2);
        dossiersRepository.save(dossier2);

        Contracts contracts1 = new Contracts();
        contracts1.setNumeroContract("3221");
        contracts1.setMarkets(market1);
        contractsRepository.save(contracts1);

        System.out.println(">>> Données initialisées avec succès !");
    }
}
