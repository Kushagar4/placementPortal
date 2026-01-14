package com.placementPortal.placementPortal.jobanddrivemanagement.service;

import com.placementPortal.placementPortal.jobanddrivemanagement.model.Job;
import com.placementPortal.placementPortal.jobanddrivemanagement.repo.JobRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class JobServiceImpl {

    private JobRepository jobRepository;

    public JobServiceImpl(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job createNewJob(Job job, MultipartFile image)throws Exception{
        job.setImageName(image.getName());
        job.setImageType(image.getContentType());
        job.setImageData(image.getBytes());
        return jobRepository.save(job);
    }
    public List<Job> getAllJob(Long id){
        return jobRepository.findAll();
    }

    public Job getById(Long id){
        return jobRepository.findById(id).orElse(null);
    }

    public Job updateJob(Long id, MultipartFile image)throws Exception{
        return null;
    }
    public List<Job> search(String keyword){
       return jobRepository.findBycompanyNameContainingOrjobTitleContaining(keyword,keyword);
    }



    public void delete(Long id){
        jobRepository.deleteById(id);

    }

}
