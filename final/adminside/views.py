from django.shortcuts import render,redirect
from django.http import HttpResponse
from user.models import *
from django.urls import reverse
from urllib.parse import urlencode
from django.http import HttpResponseRedirect

# Create your views here.
def dashboard(request):
    return render(request,"dashboard.html")

def categorys(request):
    if request.POST.get("btnAddCat"):
        c=category()
        c.categoryname=request.POST.get("txtCatName")
        c.save()
        return redirect(categorys)
    temp={
        "category":category.objects.all(),    
    }
    return render(request,"categorys.html",temp)

def delCategory(request):
    id=request.GET.get("id")
    c=category.objects.filter(categoryid=id).first()
    c.delete()
    return redirect(categorys)

def updCategorys(request):
    id=request.GET.get("id")
    c=category.objects.filter(categoryid=id).first()
    temp={
        "c":c,
    }
    if request.POST.get("btnUpdCat"):
        c.categoryname=request.POST.get("txtCatName")
        c.save()
        return redirect(categorys)
    return render(request,"updCategorys.html",temp)

def subCategorys(request):
    if request.POST.get("btnAddSubCat"):
        s=subcategory()
        s.subcategoryname=request.POST.get("txtSubCatName")
        s.categoryid=category.objects.filter(categoryid=request.POST.get("category")).first()
        s.save()
        return redirect(subCategorys)
    temp={
        "category":category.objects.all(),
        "subCategory":subcategory.objects.all()
    }
    return render(request,"subCategorys.html",temp)

def delSubCategory(request):
    id=request.GET.get("id")
    s=subcategory.objects.filter(subcategoryid=id).first()
    s.delete()
    return redirect(subCategorys)

def updSubCategorys(request):
    id=request.GET.get("id")
    s=subcategory.objects.filter(subcategoryid=id).first()
    temp={
        "s":s,
        "category":category.objects.all()
    }
    if request.POST.get("btnUpdSubCat"):
        s.subcategoryname=request.POST.get("txtSubCatName")
        s.categoryid=category.objects.filter(categoryid=request.POST.get("category")).first()
        s.save()
        return redirect(subCategorys)
    return render(request,"updSubCategorys.html",temp)

def states(request):
    if request.POST.get("btnAddState"):
        s=state()
        s.statename=request.POST.get("txtStateName")
        s.save()
        return redirect(states)
    temp={
        "state":state.objects.all(),    
    }
    return render(request,"states.html",temp)

def delState(request):
    id=request.GET.get("id")
    s=state.objects.filter(stateid=id).first()
    s.delete()
    return redirect(states)

def updStates(request):
    id=request.GET.get("id")
    s=state.objects.filter(stateid=id).first()
    temp={
        "s":s,
    }
    if request.POST.get("btnUpdState"):
        s.statename=request.POST.get("txtStateName")
        s.save()
        return redirect(states)
    return render(request,"updStates.html",temp)

def citys(request):
    if request.POST.get("btnAddCity"):
        c=city()
        c.cityname=request.POST.get("txtCityName")
        c.stateid=state.objects.filter(stateid=request.POST.get("state")).first()
        c.save()
        return redirect(citys)
    temp={
        "city":city.objects.all(),    
        "state":state.objects.all()
    }
    return render(request,"citys.html",temp)

def delCity(request):
    id=request.GET.get("id")
    c=city.objects.filter(cityid=id).first()
    c.delete()
    return redirect(citys)

def updCitys(request):
    id=request.GET.get("id")
    c=city.objects.filter(cityid=id).first()
    temp={
        "c":c,
        "state":state.objects.all()
    }
    if request.POST.get("btnUpdCity"):
        c.cityname=request.POST.get("txtCityName")
        c.save()
        return redirect(citys)
    return render(request,"updCitys.html",temp)

def viewUsers(request):
    temp={
        "user":user.objects.all()
    }
    return render(request,"viewUsers.html",temp)

def viewImages(request):
    temp={
        "image":image.objects.all()
    }
    return render(request,"viewImages.html",temp)

def viewAuctions(request):
    temp={
        "auction":auction.objects.all()
    }
    return render(request,"viewAuctions.html",temp)