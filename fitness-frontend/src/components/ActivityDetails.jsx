import { Box, Card, CardContent, Divider, Typography } from '@mui/material'
import React, { useEffect, useState } from 'react'
import { useParams } from 'react-router'
import { getActivityDetail } from '../services/api';

const ActivityDetails = () => {
  const {id} = useParams();
  const [activity,setActivity] = useState(null);
  const [recommendation,setRecommendation] = useState(null);

  useEffect(()=>{
    const fetchActivityDetail = async ()=>{
      try {
        const response  = await getActivityDetail(id);
        setActivity(response.data);
        setRecommendation(response.data.recommendation);
      } catch (error) {
          console.log(error);
      }
    }

    fetchActivityDetail();
  },[id]);

  if(!activity){
    return <Typography>Loading...</Typography>
  }

  return (
    <Box sx={{ p: 2, mx:'auto',maxwidth:800}}>
      <Card sx={{mb:2}}>
        <CardContent>
          <Typography variant='h5' gutterBottom>Activity Details</Typography>
          <Typography>Type:{activity.type}</Typography>
          <Typography>Duration:{activity.duration} minutes</Typography>
          <Typography>Calories Burned:{activity.caloriesBurned}</Typography>
          <Typography>Date:{new Date(activity.createdAt).toLocaleString()}</Typography>
          <Typography>Date:</Typography>
        </CardContent>
      </Card>

      {recommendation && (
        <Card>
          <CardContent>
            <Typography variant='h5' gutterBottom>AI Recommendation</Typography>
            <Typography variant='h6'>Analysis</Typography>
            <Typography paragraph>.{activity.recommendation}</Typography>

            <Divider sx={{my:2}}/>

            <Typography variant='h6'>Improvements</Typography>
            {activity?.improvements?.map((improvements,index)=>(
              <Typography key={index} paragraph>.{activity.improvements}</Typography>
            ))}

            <Divider sx={{my:2}}/>
            <Typography variant='h6'>Suggestions</Typography>
            {activity?.suggestions?.map((suggestion,index)=>(
              <Typography key={index} paragraph>.{suggestion}</Typography>
            ))}

            <Divider sx={{my:2}}/>

            <Typography variant='h6'>Safety GuideLines</Typography>
            {activity?.safety?.map((safety,index)=>(
              <Typography key={index} paragraph>.{safety}</Typography>
            ))}
          </CardContent>
        </Card>
      )}
    </Box>
  )
}

export default ActivityDetails