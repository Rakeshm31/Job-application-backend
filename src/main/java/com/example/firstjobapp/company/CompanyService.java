package com.example.firstjobapp.company;

import java.util.*;

public interface CompanyService {

    List<Company> getAllCompanies();

    void addCompany(Company company);

    boolean updateCompany(Company company,Long id);

    Company getCompanyById(Long id);

    boolean deleteCompany(Long id);
}
