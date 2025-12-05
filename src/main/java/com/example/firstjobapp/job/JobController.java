    package com.example.firstjobapp.job;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

    import java.util.*;

    @RestController
    //@RequestMapping("/jobs")
    public class JobController {
        private JobService jobService;

        public JobController(JobService jobService) {
            this.jobService = jobService;
        }

        @GetMapping("/jobs")
        public ResponseEntity<List<Job>>findAll(){
            jobService.findAll();
            return new ResponseEntity<>(jobService.findAll(), HttpStatus.OK);
        }

        @PostMapping("/jobs")
        public ResponseEntity<String> createJob(@RequestBody Job job){
            jobService.createJob(job);
            return new ResponseEntity<>("Job created", HttpStatus.CREATED);
        }

        @GetMapping("/jobs/{id}")
        public ResponseEntity<Job> getJobById(@PathVariable Long id){
            Job job=jobService.getJobById(id);
            if(job!=null) return new ResponseEntity<>(job,HttpStatus.OK);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        @DeleteMapping("/jobs/{id}")
        public ResponseEntity<String> deleteJobById(@PathVariable Long id){
            boolean deleted=jobService.deleteJobById(id);
            if(deleted) return new ResponseEntity<>("Job deleted", HttpStatus.OK);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        @PutMapping("/jobs/{id}")
        //@RequestMapping(value="/jobs/{id}",method=RequestMethod.PUT)
        public ResponseEntity<String>  updateJobById(@PathVariable Long id,@RequestBody Job job){
            boolean updated= jobService.updateJobById(id,job);
            if(updated) return new ResponseEntity<>("Job updated", HttpStatus.OK);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
