const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080'

const getCityRoubaix = API_URL + '/city/roubaix'
const getAllSport = API_URL + '/sports/'
const getLicenceCriteriaBase = API_URL + '/licensees/criteria?'
const getAllLicence = API_URL + '/licensees/'
const postSport = API_URL + '/sports'
const postLicence = API_URL + '/licensees'
const putLicenceUrl = API_URL + '/licensees'


export {
  getCityRoubaix,
  getAllSport,
  getLicenceCriteriaBase,
  getAllLicence,
  postSport,
  postLicence,
  putLicenceUrl
}