from django.urls import path
from .import views

urlpatterns = [
    path("",views.dashboard,name="dashboard"),
    path("categorys",views.categorys,name="categorys"),
    path("delCategory",views.delCategory,name="delCategory"),
    path("updCategorys",views.updCategorys,name="updCategorys"),
    path("subCategorys",views.subCategorys,name="subCategorys"),
    path("delSubCategory",views.delSubCategory,name="delSubCategory"),
    path("updSubCategorys",views.updSubCategorys,name="updSubCategorys"),
    path("states",views.states,name="states"),
    path("delState",views.delState,name="delState"),
    path("updStates",views.updStates,name="updStates"),
    path("citys",views.citys,name="citys"),
    path("delCity",views.delCity,name="delCity"),
    path("updCitys",views.updCitys,name="updCitys"),
    path("viewUsers",views.viewUsers,name="viewUsers"),
    path("viewImages",views.viewImages,name="viewImages"),
    path("viewAuctions",views.viewAuctions,name="viewAuctions")
]