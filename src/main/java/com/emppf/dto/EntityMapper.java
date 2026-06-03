package com.emppf.dto;

import com.emppf.model.*;

public class EntityMapper {

    public static MarketsDTO toDTO(Markets entity) {
        if (entity == null) return null;
        return new MarketsDTO(
            entity.getId(),
            entity.getNumeroMarket(),
            entity.getIntitule(),
            entity.getObjet(),
            entity.getMontant(),
            entity.getDelaiExecution(),
            entity.getFinancement(),
            entity.getDateLancement(),
            entity.getDateApprobation(),
            entity.getDateNotification(),
            entity.getNumeroOs(),
            entity.getLieuLivraisonTravaux(),
            entity.isDisponibiliteBudgetaireVerifiee(),
            entity.isCreditsValides(),
            entity.getStatus(),
            entity.getTypeMarket(),
            toDTO(entity.getPlanAnnuelPassation())
        );
    }

    public static ContractsDTO toDTO(Contracts entity) {
        if (entity == null) return null;
        return new ContractsDTO(
            entity.getId(),
            entity.getNumeroContract(),
            entity.getDateSignedOn(),
            entity.getDateExpiresOn(),
            entity.getDateArchivage(),
            entity.getStatusContrat(),
            entity.getStatutExecution(),
            entity.getDescription(),
            entity.getBudget(),
            entity.getRetenueGarantie(),
            entity.isAvanceAccordee(),
            entity.isDossierPhysiqueArchive(),
            entity.isClotureFinanciereValidee(),
            entity.isConformitePiecesFinalesVerifiee(),
            entity.isArchivageFinancierEffectue(),
            toDTO(entity.getMarkets())
        );
    }

    public static EntreprisesDTO toDTO(Entreprises entity) {
        if (entity == null) return null;
        return new EntreprisesDTO(
            entity.getId(),
            entity.getNom(),
            entity.getAdresse(),
            entity.getTelephone(),
            entity.getEmail(),
            entity.getRepresentant(),
            entity.getRaisonSociale(),
            entity.getStatusJuridique(),
            entity.getNumeroRegistre(),
            entity.getNif(),
            entity.getStatut()
        );
    }

    public static UsersDTO toDTO(Users entity) {
        if (entity == null) return null;
        return new UsersDTO(
            entity.getId(),
            entity.getFirstName(),
            entity.getLastName(),
            entity.getEmail(),
            entity.getTelephone(),
            entity.isActif(),
            entity.getDateCreation(),
            entity.getRole()
        );
    }

    public static PlanAnnuelPassationDTO toDTO(PlanAnnuelPassation entity) {
        if (entity == null) return null;
        return new PlanAnnuelPassationDTO(
            entity.getId(),
            entity.getAnnee(),
            entity.getDateCreation(),
            entity.getReferenceBudgetaire(),
            entity.isValide(),
            toDTO(entity.getPrm()),
            toDTO(entity.getDaf())
        );
    }

    public static RapportExecutionDTO toDTO(RapportExecution entity) {
        if (entity == null) return null;
        return new RapportExecutionDTO(
            entity.getId(),
            entity.getTitre(),
            entity.getEtatAvancement(),
            entity.getActivitesRealisees(),
            entity.getDifficultesRencontrees(),
            entity.getPerspectives(),
            entity.getDateRapport(),
            entity.getContract() != null ? entity.getContract().getId() : null
        );
    }

    public static TransactionsDTO toDTO(Transactions entity) {
        if (entity == null) return null;
        return new TransactionsDTO(
            entity.getId(),
            entity.getMontantAvance(),
            entity.getMontantTransaction(),
            entity.getSoldeRestant(),
            entity.getDateTransaction(),
            entity.getDescription(),
            entity.getType(),
            entity.getContracts() != null ? entity.getContracts().getId() : null
        );
    }

    public static DossiersDTO toDTO(Dossiers entity) {
        if (entity == null) return null;
        return new DossiersDTO(
            entity.getId(),
            entity.getUrl(),
            entity.getIntitule(),
            entity.getNomFichier(),
            entity.getTypeFichier(),
            entity.getDateUpload(),
            toDTO(entity.getEntreprises()),
            toDTO(entity.getMarkets())
        );
    }
}
