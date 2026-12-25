# API Reference

## Health
`GET /api/v1/health`
`GET /api/v1/ready`
`GET /actuator/health`

## Members
`POST /api/v1/ingest/members`
`GET /api/v1/members/{mbrId}`
`GET /api/v1/members/call-list`

## Claims
`POST /api/v1/ingest/claims`
`GET /api/v1/claims/{mbrId}`

## Outcomes
`POST /api/v1/outcomes`
`GET /api/v1/outcomes/{mbrId}`

## Admin
`GET /api/v1/admin/stats`

Dashboard:
`/admin.html`

Tenant header:
`X-Tenant-Id`

Default tenant:
`lakeshore`
