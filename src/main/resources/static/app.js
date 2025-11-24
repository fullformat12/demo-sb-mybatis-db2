$(function () {
    const emptyAdapter = new $.jqx.dataAdapter({ datatype: 'array', localdata: [] });

    $("#employeeGrid").jqxGrid({
        width: '100%',
        autoheight: true,
        autowidth: true,
        theme: 'base',
        sortable: true,
        filterable: true,
        columnsresize: true,
        source: emptyAdapter,
        columns: [
            { text: 'ID', datafield: 'id', width: 80 },
            { text: 'Name', datafield: 'name', width: 220 },
            { text: 'Department', datafield: 'department', width: 160 },
            { text: 'Salary', datafield: 'salary', cellsformat: 'c2', width: 140 },
            { text: 'Join Date', datafield: 'joinDate', cellsformat: 'yyyy-MM-dd', width: 160 }
        ]
    });

    $("#searchBtn").on("click", async function () {
        const keyword = $("#searchInput").val().trim();
        const url = keyword
            ? `/api/employees/search?keyword=${encodeURIComponent(keyword)}`
            : `/api/employees/search`;

        try {
            const resp = await fetch(url, { headers: { 'Accept': 'application/json' }, cache: 'no-store' });
            if (!resp.ok) throw new Error(`HTTP ${resp.status}`);

            const employees = await resp.json();
            const source = {
                datatype: 'array',
                localdata: employees,
                datafields: [
                    { name: 'id', type: 'number' },
                    { name: 'name', type: 'string' },
                    { name: 'department', type: 'string' },
                    { name: 'salary', type: 'number' },
                    { name: 'joinDate', type: 'date' }
                ]
            };

            const dataAdapter = new $.jqx.dataAdapter(source);
            $("#employeeGrid").jqxGrid({ source: dataAdapter });
            $("#employeeGrid").jqxGrid('autoresizecolumns', 'all');

        } catch (err) {
            console.error("Lỗi khi nạp dữ liệu:", err);
            alert("Không thể tải dữ liệu. Kiểm tra console để xem chi tiết.");
        }
    });
});

// Nút tải báo cáo
document.getElementById('btnExport').addEventListener('click', function () {
    fetch('/api/employees/report')
        .then(r => r.blob())
        .then(blob => {
            const url = URL.createObjectURL(blob);
            const a = document.createElement('a');
            a.href = url;
            a.download = 'EmployeeReport.pdf';
            a.click();
            URL.revokeObjectURL(url);
        });
});

// Nút xem trực tiếp
document.getElementById('btnView').addEventListener('click', function () {
    window.open('/api/employees/report/view', '_blank');
});

document.getElementById('btnExcel').addEventListener('click', function () {
    const name = (document.getElementById('searchName')?.value || '').trim();
    const dept = (document.getElementById('searchDept')?.value || '').trim();

    const params = new URLSearchParams();
    if (name) params.append('name', name);
    if (dept) params.append('dept', dept);

    fetch('/api/employees/export-excel?' + params.toString())
        .then(r => r.blob())
        .then(blob => {
            const url = URL.createObjectURL(blob);
            const a = document.createElement('a');
            a.href = url;
            a.download = 'EmployeeReport.xlsx';
            a.click();
            URL.revokeObjectURL(url);
        });
});
