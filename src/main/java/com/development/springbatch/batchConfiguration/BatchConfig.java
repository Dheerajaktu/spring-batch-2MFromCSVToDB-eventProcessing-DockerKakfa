package com.development.springbatch.batchConfiguration;


import com.development.springbatch.entity.CustomerEntity;
import com.development.springbatch.repository.CustomerRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.LineMapper;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.batch.item.file.mapping.DefaultLineMapper;
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.FileSystemResource;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.beans.PropertyEditorSupport;
import java.time.LocalDate;
import java.util.Map;

@Slf4j
@Configuration
@EnableBatchProcessing
@AllArgsConstructor
@NoArgsConstructor
public class BatchConfig {

    @Autowired
    private CustomerRepository customerRepository;

    /* ITEM READER */
    @Bean
    public FlatFileItemReader<CustomerEntity> reader() {
        FlatFileItemReader<CustomerEntity> reader = new FlatFileItemReader<>();
        reader.setResource(new ClassPathResource("customers-2000000.csv"));
        reader.setName("csvReader");
        reader.setLinesToSkip(1);//
        reader.setLineMapper(lineMapper());
        return reader;
    }


    public LineMapper<CustomerEntity> lineMapper() {
        DefaultLineMapper<CustomerEntity> lineMapper = new DefaultLineMapper<>();
        DelimitedLineTokenizer delimitedLineTokenizer = new DelimitedLineTokenizer();
        delimitedLineTokenizer.setDelimiter(",");
        delimitedLineTokenizer.setStrict(false);
        /* index is a dummy field */
        delimitedLineTokenizer.setQuoteCharacter('"'); // handles commas inside quotes
        delimitedLineTokenizer.setIncludedFields(new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11}); // Skip column 0 (index)
        // Column names matching your entity properties (order matches CSV columns)
        delimitedLineTokenizer.setNames(
//                "index",           // Column 0 - will be ignored
                "customerId",      // Column 1
                "firstName",       // Column 2
                "lastName",        // Column 3
                "companyName",     // Column 4
                "city",            // Column 5
                "country",         // Column 6
                "phoneNumber1",    // Column 7
                "phoneNumber2",    // Column 8
                "email",           // Column 9
                "subscriptionDate",// Column 10
                "website"          // Column 11
        );
        BeanWrapperFieldSetMapper<CustomerEntity> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(CustomerEntity.class);
        lineMapper.setLineTokenizer(delimitedLineTokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);
        return lineMapper;
    }




    /* ITEM PROCESSOR */
    @Bean
    public CustomerItemProcessor processor() {
        return new CustomerItemProcessor();
    }




    
    /* ITEM WRITERS */
    @Bean
    public RepositoryItemWriter<CustomerEntity> writer() {
        RepositoryItemWriter<CustomerEntity> writer = new RepositoryItemWriter<>();
        writer.setRepository(customerRepository);
        writer.setMethodName("save");
        return writer;
    }




    /* STEP CREATION */
    @Bean
    public Step step1(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new StepBuilder("step1", jobRepository)
                .<CustomerEntity, CustomerEntity>chunk(10000, transactionManager)
                .reader(reader())
                .processor(processor())
                .writer(writer())
                .build();
    }




    /* JOB CREATION */
    @Bean
    public Job job(JobRepository jobRepository, PlatformTransactionManager transactionManager) {
        return new JobBuilder("importCSV", jobRepository)
                .flow(step1(jobRepository, transactionManager))
                .end()
                .build();
    }



}
